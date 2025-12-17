package LAB5;

public class Lab5 {

    public static void main(String[] args) {
        int recordBookNumber = 4216;

        int c3 = Math.floorMod(recordBookNumber, 3);
        int c17 = Math.floorMod(recordBookNumber, 17);

        StringBuffer inputText = new StringBuffer(
                "Cat\t\t runs   fast.  Dog runs too!   Cat  sleeps.\n"
                        + "Do cats run?   Yes,\t cats run."
        );

        try {
            if (c3 != 1) {
                throw new IllegalStateException("This solution is written for C3=1 (StringBuffer). Current C3=" + c3);
            }
            if (c17 != 0) {
                throw new IllegalStateException("This solution is written for C17=0 (action #0). Current C17=" + c17);
            }

            Text text = TextParser.parse(inputText);
            TextAnalyzer.Result result = TextAnalyzer.findMaxSentenceCountWithSameWords(text);

            System.out.println("Record book number: " + recordBookNumber);
            System.out.println("Derived constants: C3=" + c3 + ", C17=" + c17);
            System.out.println("Text variable type: StringBuffer");
            System.out.println("Whitespace rule: multiple spaces/tabs -> single space");
            System.out.println("Task: find the maximum number of sentences that share the same word");
            System.out.println();

            System.out.println("Sentences found: " + result.getSentenceCount());
            System.out.println("Maximum sentence count sharing a word: " + result.getMaxCount());
            System.out.println("Word(s) that appear in that many sentences: " + result.getWords());

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
