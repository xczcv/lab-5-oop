package LAB5;

import java.util.*;

public final class TextAnalyzer {

    private TextAnalyzer() {}

    public static Result findMaxSentenceCountWithSameWords(Text text) {
        if (text == null) throw new IllegalArgumentException("Text is null");

        Sentence[] sentences = text.getSentences();
        if (sentences.length == 0) throw new IllegalArgumentException("Text has no sentences");

        Map<String, Integer> sentenceCountsByWord = new HashMap<>();

        for (Sentence s : sentences) {
            Set<String> uniqueWords = new HashSet<>();
            for (Word w : s.getWords()) {
                uniqueWords.add(w.getNormalized());
            }
            for (String w : uniqueWords) {
                sentenceCountsByWord.put(w, sentenceCountsByWord.getOrDefault(w, 0) + 1);
            }
        }

        int max = 0;
        for (int v : sentenceCountsByWord.values()) {
            if (v > max) max = v;
        }

        Set<String> bestWords = new TreeSet<>();
        for (Map.Entry<String, Integer> e : sentenceCountsByWord.entrySet()) {
            if (e.getValue() == max) bestWords.add(e.getKey());
        }

        return new Result(sentences.length, max, bestWords);
    }

    public static final class Result {
        private final int sentenceCount;
        private final int maxCount;
        private final Set<String> words;

        public Result(int sentenceCount, int maxCount, Set<String> words) {
            this.sentenceCount = sentenceCount;
            this.maxCount = maxCount;
            this.words = Collections.unmodifiableSet(new LinkedHashSet<>(words));
        }

        public int getSentenceCount() {
            return sentenceCount;
        }

        public int getMaxCount() {
            return maxCount;
        }

        public Set<String> getWords() {
            return words;
        }
    }
}
