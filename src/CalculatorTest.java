public class CalculatorTest {
    public static void testAddPositiveNumbers() {
        Calculator calc = new Calculator();
        int result = calc.add(5, 3);
        if (result == 8) {
            System.out.println("Test 1 passed");
        } else {
            throw new AssertionError("Test 1 failed: expected 8, got " + result);
        }
    }
    public static void testAddNegativeNumbers() {
        Calculator calc = new Calculator();
        int result = calc.add(-4, -6);
        if (result == -10) {
            System.out.println("Test 2 passed");
        } else {
            throw new AssertionError("Test 2 failed: expected -10, got " + result);
        }
    }
    public static void main(String[] args) {
        testAddPositiveNumbers();
        testAddNegativeNumbers();
        System.out.println("All tests passed!");
    }
}
