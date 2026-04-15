package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import src.Grader;
public class GraderTest {

    @Test
    void testStatementCoverage() {
        Grader grader = new Grader();
        int[] input = {2, 8};
        assertEquals("Fail Pass", grader.checkScores(input));
    }

    @Test
    void testPathEmpty() {
        Grader grader = new Grader();
        assertEquals("No scores", grader.checkScores(new int[]{}));
    }

    @Test
    void testPathNull() {
        Grader grader = new Grader();
        assertEquals("No scores", grader.checkScores(null));
    }
}
