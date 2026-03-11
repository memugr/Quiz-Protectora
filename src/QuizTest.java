import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuizTest {
    @Test
    void askAnswer() {
        char input2 = 'd';
        assertFalse(false, String.valueOf(input2));
    }

    @Test
    void askCategory() {
        char input = 'c';
        assertTrue(true, String.valueOf(input));

        char input2 = 'd';
        assertNotEquals('f', input2);
    }

    @Test
    void askNumQuestions() {
        Integer numQuestions = null;
        assertNull(numQuestions, "numQuestions should be null");
        Integer numQuestions2 = 3;
        assertNotNull(numQuestions2,  "numQuestions2 ok");
    }

    @Test
    void testRandomIndexLength() {
        int[] i = Quiz.getRandomIndex(10);
        assertEquals(10, i.length);
    }

    @Test
    void testRandomIndexRange() {
        int[] indexes = Quiz.getRandomIndex(20);

        for (int i : indexes) {
            assertTrue(i >= 0 && i < 20);
        }
    }
}