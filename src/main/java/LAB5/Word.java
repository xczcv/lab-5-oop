package LAB5;

import java.util.Locale;
import java.util.Objects;

public final class Word implements SentenceElement {

    private final Letter[] letters;

    public Word(Letter[] letters) {
        if (letters == null || letters.length == 0) {
            throw new IllegalArgumentException("letters must not be null/empty");
        }
        this.letters = letters.clone();
    }

    public Letter[] getLetters() {
        return letters.clone();
    }

    public String getText() {
        StringBuilder sb = new StringBuilder(letters.length);
        for (Letter l : letters) sb.append(l.getValue());
        return sb.toString();
    }

    public String getNormalized() {
        return getText().toLowerCase(Locale.ROOT);
    }

    @Override
    public String toString() {
        return getText();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Word)) return false;
        Word word = (Word) o;
        return Objects.equals(getNormalized(), word.getNormalized());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNormalized());
    }
}
