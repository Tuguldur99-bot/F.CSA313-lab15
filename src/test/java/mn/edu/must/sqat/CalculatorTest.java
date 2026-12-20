package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: 0-ээр үржихэд 0")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
        assertEquals(0, calc.multiply(0, 5));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-6, calc.multiply(-2, 3));
        assertEquals(6, calc.multiply(-2, -3));
    }

    @Test
    @DisplayName("divide: энгийн тохиолдол")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: үлдэгдэлтэй хуваалт 0 руу тасарна")
    void divideTruncatesTowardZero() {
        assertEquals(3, calc.divide(7, 2));
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: 0-ийг хуваахад 0")
    void divideZeroByNumber() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад IllegalArgumentException")
    void divideByZeroThrows() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", ex.getMessage());
    }

    @Test
    @DisplayName("multiply: int хэтэрвэл ArithmeticException")
    void multiplyOverflowThrows() {
        assertThrows(ArithmeticException.class, () -> calc.multiply(Integer.MAX_VALUE, 2));
        assertEquals(Integer.MAX_VALUE, calc.multiply(Integer.MAX_VALUE, 1));
    }

    @Test
    @DisplayName("divide: MIN_VALUE / -1 хэтэрвэл ArithmeticException")
    void divideMinValueByMinusOneThrows() {
        assertThrows(ArithmeticException.class, () -> calc.divide(Integer.MIN_VALUE, -1));
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, 1));
    }

    @Test
    @DisplayName("percentOf: энгийн хувь")
    void percentOfBasic() {
        assertEquals(25.0, calc.percentOf(1, 4), 1e-9);
        assertEquals(150.0, calc.percentOf(3, 2), 1e-9);
    }

    @Test
    @DisplayName("percentOf: хуваагч 0 үед 0 буцаана")
    void percentOfZeroDivisorReturnsZero() {
        assertEquals(0.0, calc.percentOf(5, 0), 1e-9);
    }
}
