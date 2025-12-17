package LAB5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextParserTest {

    @Test
    void normalizeSpacesAndTabs_collapsesSequences() {
        String raw = "A\t\tB   C\t D";
        String normalized = TextParser.normalizeSpacesAndTabs(raw);
        assertEquals("A B C D", normalized);
    }

    @Test
    void parse_createsTextSentenceWordStructure() {
        StringBuffer input = new StringBuffer("Cat runs. Dog runs!");
        Text text = TextParser.parse(input);

        assertEquals(2, text.size());

        Sentence first = text.getSentences()[0];
        Word[] words1 = first.getWords();
        assertTrue(words1.length >= 2);
        assertEquals("cat", words1[0].getNormalized());
    }

    @Test
    void parse_throwsOnEmpty() {
        assertThrows(IllegalArgumentException.class, () -> TextParser.parse(new StringBuffer("   \t   ")));
    }
}
