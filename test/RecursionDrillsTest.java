/*
 * RecursionDrillsTest.java -- unit tests for the Lesson 17 practice
 * ICS 4U0 - Lesson 17 Practice: RecursionDrills
 *
 * Three kinds of tests:
 *   - An output test runs RecursionDrills.main(): it types the input on
 *     System.in and checks what it prints.
 *   - Method tests call sumUpTo, multiply and sumList directly.
 *   - A structure test reads src/RecursionDrills.java as text to check
 *     that all three methods use recursion, not loops.
 * You don't need to change this file -- just run the tests (see README.md)
 * and fix RecursionDrills.java until they all pass.
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RecursionDrillsTest {

    private InputStream originalIn;
    private PrintStream originalOut;
    private Locale originalLocale;

    @BeforeEach
    public void redirectIoAndPinLocale() {
        originalIn = System.in;
        originalOut = System.out;
        originalLocale = Locale.getDefault();
        // printf follows the default locale -- pin it so output is the
        // same on every machine.
        Locale.setDefault(Locale.CANADA);
    }

    @AfterEach
    public void restoreIoAndLocale() {
        System.setIn(originalIn);
        System.setOut(originalOut);
        Locale.setDefault(originalLocale);
    }

    /**
     * Feeds {@code input} to RecursionDrills.main() on System.in and returns
     * everything it printed to System.out.
     */
    private String run(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

        RecursionDrills.main(new String[0]);

        return captured.toString(StandardCharsets.UTF_8);
    }

    /**
     * Compares output line by line, trimming trailing whitespace on each
     * line and ignoring one blank line at the very end (println's final
     * newline). Everything else is compared exactly.
     */
    private void assertOutputEquals(String expected, String actual) {
        String[] expectedLines = expected.stripTrailing().split("\n", -1);
        String[] actualLines = actual.stripTrailing().split("\n", -1);

        assertEquals(expectedLines.length, actualLines.length,
                "Expected " + expectedLines.length + " line(s) of output, got " + actualLines.length
                        + ".\n--- expected ---\n" + expected + "--- actual ---\n" + actual);

        for (int i = 0; i < expectedLines.length; i++) {
            assertEquals(expectedLines[i].stripTrailing(), actualLines[i].stripTrailing(),
                    "Line " + (i + 1) + " didn't match.\n--- expected ---\n" + expected
                            + "--- actual ---\n" + actual);
        }
    }

    /** A fresh ArrayList holding the given numbers. */
    private ArrayList<Integer> listOf(Integer... values) {
        return new ArrayList<>(List.of(values));
    }

    // ------------------------------------------------------------------
    // Output test: RecursionDrills.main
    // ------------------------------------------------------------------

    @Test
    public void exampleFromReadme() {
        String input = "5\n4\n3\n10 20 30\n";
        String expected = "sumUpTo(5) = 15\n"
                + "multiply(4, 3) = 12\n"
                + "sumList([10, 20, 30]) = 60\n";
        assertOutputEquals(expected, run(input));
    }

    // ------------------------------------------------------------------
    // Method tests: sumUpTo
    // ------------------------------------------------------------------

    @Test
    public void sumUpToOneIsOne() {
        // The base case. Adding up from 1 to 1 is just 1.
        assertEquals(1, RecursionDrills.sumUpTo(1), "sumUpTo(1)");
    }

    @Test
    public void sumUpToAddsNEachTime() {
        // Returning sumUpTo(n - 1) on its own drops n every time, so every
        // answer comes out as the base case's value.
        assertEquals(15, RecursionDrills.sumUpTo(5), "sumUpTo(5)");
        assertEquals(5050, RecursionDrills.sumUpTo(100), "sumUpTo(100)");
    }

    @Test
    public void sumUpToReachesItsBaseCase() {
        try {
            RecursionDrills.sumUpTo(5);
        } catch (StackOverflowError e) {
            fail("sumUpTo(5) never stopped (StackOverflowError). Check that the recursive "
                    + "call is on a smaller number, and that it can reach your base case.");
        }
    }

    // ------------------------------------------------------------------
    // Method tests: multiply
    // ------------------------------------------------------------------

    @Test
    public void multiplyByZeroIsZero() {
        // Adding a number zero times gives 0. A base case of b == 1 never
        // stops when b starts at 0, and a base case that returns a instead
        // of 0 gets this wrong.
        try {
            assertEquals(0, RecursionDrills.multiply(4, 0), "multiply(4, 0)");
        } catch (StackOverflowError e) {
            fail("multiply(4, 0) never stopped (StackOverflowError). What should a number "
                    + "added zero times be? Make that your base case.");
        }
    }

    @Test
    public void multiplyAddsAEachTime() {
        // Returning multiply(a, b - 1) on its own drops the a, so every
        // answer comes out as the base case's value.
        assertEquals(12, RecursionDrills.multiply(4, 3), "multiply(4, 3)");
        assertEquals(7, RecursionDrills.multiply(7, 1), "multiply(7, 1)");
        assertEquals(54, RecursionDrills.multiply(6, 9), "multiply(6, 9)");
    }

    @Test
    public void multiplyReachesItsBaseCase() {
        try {
            RecursionDrills.multiply(4, 5);
        } catch (StackOverflowError e) {
            fail("multiply(4, 5) never stopped (StackOverflowError). Check that the recursive "
                    + "call has one fewer a to add, and that it can reach your base case.");
        }
    }

    // ------------------------------------------------------------------
    // Method tests: sumList
    // ------------------------------------------------------------------

    @Test
    public void sumListEmptyListIsZero() {
        // The base case. There is nothing to add, so the total is 0.
        assertEquals(0, RecursionDrills.sumList(new ArrayList<>()), "sumList([])");
    }

    @Test
    public void sumListAddsEveryElement() {
        // Every number counts once: none skipped, none added twice.
        assertEquals(60, RecursionDrills.sumList(listOf(10, 20, 30)), "sumList([10, 20, 30])");
        assertEquals(7, RecursionDrills.sumList(listOf(7)), "sumList([7])");
        assertEquals(15, RecursionDrills.sumList(listOf(1, 2, 3, 4, 5)), "sumList([1, 2, 3, 4, 5])");
    }

    @Test
    public void sumListReachesItsBaseCase() {
        // Using get(0) without removing anything hands the same list to the
        // next call, so it never gets shorter.
        try {
            RecursionDrills.sumList(listOf(10, 20, 30));
        } catch (StackOverflowError e) {
            fail("sumList never stopped (StackOverflowError). Check that the list you pass "
                    + "to the recursive call is shorter than the one you were given.");
        }
    }

    // ------------------------------------------------------------------
    // Structure test: reads RecursionDrills.java as text
    // ------------------------------------------------------------------

    /** RecursionDrills.java with // and block comments removed. */
    private String exerciseCode() {
        Path path = Path.of("src", "RecursionDrills.java");
        if (!Files.exists(path)) {
            path = Path.of("..", "src", "RecursionDrills.java");
        }
        try {
            String code = Files.readString(path, StandardCharsets.UTF_8);
            code = code.replaceAll("(?s)/\\*.*?\\*/", "");
            code = code.replaceAll("//[^\n]*", "");
            return code;
        } catch (IOException e) {
            fail("Couldn't read src/RecursionDrills.java: " + e.getMessage());
            return null;
        }
    }

    /** The code between a method's opening { and its matching }. */
    private String methodBody(String code, String header) {
        int start = code.indexOf(header);
        if (start < 0) {
            fail("Couldn't find \"" + header + "\" in RecursionDrills.java. Don't change the method headers.");
        }
        int open = code.indexOf('{', start);
        int depth = 0;
        for (int i = open; i < code.length(); i++) {
            if (code.charAt(i) == '{') {
                depth++;
            } else if (code.charAt(i) == '}') {
                depth--;
                if (depth == 0) {
                    return code.substring(open + 1, i);
                }
            }
        }
        fail("Couldn't find the end of " + header + ".");
        return null;
    }

    @Test
    public void methodsUseRecursionNotLoops() {
        String code = exerciseCode();
        String[][] methods = {
            {"sumUpTo", methodBody(code, "public static int sumUpTo(")},
            {"multiply", methodBody(code, "public static int multiply(")},
            {"sumList", methodBody(code, "public static int sumList(")}
        };
        for (String[] method : methods) {
            String name = method[0];
            String body = method[1];
            assertFalse(body.matches("(?s).*\\b(for|while)\\s*\\(.*"),
                    name + " uses a loop. Solve it with recursion instead: no for or while.");
            assertTrue(body.contains(name + "("),
                    name + " never calls itself. A recursive method needs a recursive call.");
        }
    }
}
