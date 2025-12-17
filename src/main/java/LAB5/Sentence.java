package LAB5;

import java.util.ArrayList;
import java.util.List;

public final class Sentence {

    private final SentenceElement[] elements;

    public Sentence(SentenceElement[] elements) {
        if (elements == null || elements.length == 0) {
            throw new IllegalArgumentException("Sentence elements must not be null/empty");
        }
        this.elements = elements.clone();
    }

    public SentenceElement[] getElements() {
        return elements.clone();
    }

    public Word[] getWords() {
        List<Word> words = new ArrayList<>();
        for (SentenceElement el : elements) {
            if (el instanceof Word) {
                words.add((Word) el);
            }
        }
        return words.toArray(new Word[0]);
    }
}
