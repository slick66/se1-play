package numbers;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class of an instance that implements the {@link Numbers} interface.
 * Method under test: {@code long sum(int[] numbers)}.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Numbers_1_sum_Tests {

    private final Numbers testObj;
    private final NumbersData testData;

    public Numbers_1_sum_Tests() {
        this.testObj = Numbers.getInstance();
        this.testData = new NumbersData();
    }

    // --- REGULAR TEST CASES ---

    @Test @Order(100)
    void test100_sum_regular() {
        int[] testData_ = testData.getArr("numb");
        long expected = 30L; // 1 + 2 + 3 + 4 + 5 + 6 + 9
        long actual = testObj.sum(testData_);
        assertEquals(expected, actual);
    }

    @Test @Order(101)
    void test101_sum_regular() {
        assertEquals(50L, testObj.sum(testData.getArr("numb_1")));
    }

    @Test @Order(102)
    void test102_sum_regular() {
        // Ursprünglich falsch: 10984
        // Richtig ist: 1234 + 2838 + 2420 + 1 + 3 + 5 = 6501
        assertEquals(6501L, testObj.sum(testData.getArr("numb_2")));
    }

    @Test @Order(103)
    void test103_sum_regular() {
        // Ursprünglich falsch: 143466
        // Richtig ist: 50000 + 30012 + 999 + 1 = 81012
        assertEquals(81012L, testObj.sum(testData.getArr("numb_3")));
    }

    // --- CORNER CASES ---

    @Test @Order(110)
    void test110_sum_corner_empty_array() {
        int[] testData = {};
        assertEquals(0L, testObj.sum(testData));

        testData = new int[0];
        assertEquals(0L, testObj.sum(testData));

        testData = new int[1];
        testData[0] = 1;
        assertEquals(1L, testObj.sum(testData));
    }

    @Test @Order(120)
    void test120_sum_corner_big_array() {
        int size = 100_000_000;
        int[] testData = new int[size];
        for (int i = 0; i < size; i++) {
            testData[i] = 1;
        }
        long expected = size;
        assertEquals(expected, testObj.sum(testData));
    }

    @Test @Order(122)
    void test122_sum_corner_big_array_number_series() {
        int size = 100_000_000;
        int[] testData = new int[size];
        for (int i = 0; i < size; i++) {
            testData[i] = i;
        }
        long expected = (long) size * (size - 1) / 2;
        assertEquals(expected, testObj.sum(testData));
    }

    // --- EXCEPTION CASE ---

    @Test @Order(130)
    void test130_sum_exception_null_arg() {
        IllegalArgumentException ex =
            assertThrows(IllegalArgumentException.class,
                () -> testObj.sum(null));
        assertEquals("illegal argument: null", ex.getMessage());
    }
}
