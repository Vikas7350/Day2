public class CalculatorTest {
    public static void main(String[] args) {
        assertEquals(5, Calculator.add(2, 3), "addition");
        assertEquals(-1, Calculator.subtract(2, 3), "subtraction");
        assertEquals(6, Calculator.multiply(2, 3), "multiplication");
        assertEquals(2, Calculator.divide(6, 3), "division");
        assertDivisionByZeroFails();
        System.out.println("All calculator tests passed.");
    }

    private static void assertEquals(double expected, double actual, String operation) {
        if (Double.compare(expected, actual) != 0) {
            throw new AssertionError(
                    operation + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertDivisionByZeroFails() {
        try {
            Calculator.divide(1, 0);
            throw new AssertionError("division by zero should fail");
        } catch (IllegalArgumentException expected) {
            // Expected: division by zero is rejected.
        }
    }
}
