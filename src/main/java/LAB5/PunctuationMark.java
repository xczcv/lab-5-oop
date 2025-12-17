package LAB5;

import java.util.Objects;

public final class PunctuationMark implements SentenceElement {

    private final char value;

    public PunctuationMark(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PunctuationMark)) return false;
        PunctuationMark that = (PunctuationMark) o;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
