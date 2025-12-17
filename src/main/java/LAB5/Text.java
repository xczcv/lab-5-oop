package LAB5;

public final class Text {

    private final Sentence[] sentences;

    public Text(Sentence[] sentences) {
        if (sentences == null || sentences.length == 0) {
            throw new IllegalArgumentException("Text sentences must not be null/empty");
        }
        this.sentences = sentences.clone();
    }

    public Sentence[] getSentences() {
        return sentences.clone();
    }

    public int size() {
        return sentences.length;
    }
}
