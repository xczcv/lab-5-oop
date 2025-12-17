package LAB5;

import java.util.ArrayList;
import java.util.List;

public final class TextParser {

    private TextParser() {}

    public static Text parse(StringBuffer input) {
        if (input == null) throw new IllegalArgumentException("Input text is null");

        String normalized = normalizeSpacesAndTabs(input.toString()).trim();
        if (normalized.isEmpty()) throw new IllegalArgumentException("Input text is empty");

        List<String> sentenceStrings = splitIntoSentences(normalized);
        if (sentenceStrings.isEmpty()) throw new IllegalArgumentException("No sentences found");

        List<Sentence> sentences = new ArrayList<>();
        for (String s : sentenceStrings) {
            sentences.add(parseSentence(s));
        }

        return new Text(sentences.toArray(new Sentence[0]));
    }

    static String normalizeSpacesAndTabs(String s) {
        if (s == null) return null;
        return s.replaceAll("[\\t ]+", " ");
    }

    static List<String> splitIntoSentences(String text) {
        List<String> out = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            sb.append(c);

            if (isSentenceEnd(c)) {
                String sentence = sb.toString().trim();
                if (!sentence.isEmpty()) out.add(sentence);
                sb.setLength(0);
            }
        }

        String tail = sb.toString().trim();
        if (!tail.isEmpty()) {
            out.add(tail);
        }

        return out;
    }

    static Sentence parseSentence(String sentenceText) {
        List<SentenceElement> elements = new ArrayList<>();

        StringBuilder currentWord = new StringBuilder();
        for (int i = 0; i < sentenceText.length(); i++) {
            char c = sentenceText.charAt(i);

            if (isLetter(c) || isApostropheInsideWord(sentenceText, i)) {
                currentWord.append(c);
                continue;
            }

            flushWordIfNeeded(currentWord, elements);

            if (!Character.isWhitespace(c) && !isLetter(c)) {
                elements.add(new PunctuationMark(c));
            }
        }

        flushWordIfNeeded(currentWord, elements);

        if (elements.isEmpty()) {
            throw new IllegalArgumentException("Sentence has no elements: " + sentenceText);
        }

        return new Sentence(elements.toArray(new SentenceElement[0]));
    }

    private static void flushWordIfNeeded(StringBuilder currentWord, List<SentenceElement> elements) {
        if (currentWord.length() == 0) return;

        Letter[] letters = new Letter[currentWord.length()];
        for (int i = 0; i < currentWord.length(); i++) {
            letters[i] = new Letter(currentWord.charAt(i));
        }
        elements.add(new Word(letters));
        currentWord.setLength(0);
    }

    private static boolean isSentenceEnd(char c) {
        return c == '.' || c == '!' || c == '?';
    }

    private static boolean isLetter(char c) {
        return Character.isLetter(c);
    }

    private static boolean isApostropheInsideWord(String s, int index) {
        char c = s.charAt(index);
        if (c != '\'' && c != '’') return false;

        if (index == 0 || index == s.length() - 1) return false;

        char prev = s.charAt(index - 1);
        char next = s.charAt(index + 1);

        return isLetter(prev) && isLetter(next);
    }
}
