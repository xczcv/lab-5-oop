package LAB5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextAnalyzerTest {

    @Test
    void variant4216_constants() {
        int record = 4216;
        assertEquals(1, Math.floorMod(record, 3));
        assertEquals(0, Math.floorMod(record, 17));
    }

    @Test
    void findsMaxSentenceCountWithSameWords_basic() {
        Text text = TextParser.parse(new StringBuffer("Cat runs. Dog runs! Cat sleeps."));
        TextAnalyzer.Result r = TextAnalyzer.findMaxSentenceCountWithSameWords(text);

        assertEquals(3, r.getSentenceCount());
        assertEquals(2, r.getMaxCount());
        assertTrue(r.getWords().contains("cat"));
        assertTrue(r.getWords().contains("runs"));
    }

    @Test
    void countsWordOncePerSentence_evenIfRepeated() {
        Text text = TextParser.parse(new StringBuffer("Cat cat cat. Cat."));
        TextAnalyzer.Result r = TextAnalyzer.findMaxSentenceCountWithSameWords(text);

        assertEquals(2, r.getMaxCount());
        assertTrue(r.getWords().contains("cat"));
    }

    @Test
    void nullText_throws() {
        assertThrows(IllegalArgumentException.class, () -> TextAnalyzer.findMaxSentenceCountWithSameWords(null));
    }
}
