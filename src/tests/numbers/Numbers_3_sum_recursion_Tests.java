package numbers;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class of an instance that implements the {@link Numbers} interface.
 * Method under test: {@code long sum_recursive(int[] numbers, int i)}.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Numbers_3_sum_recursion_Tests {

    /*
     * tested object, instance that implements the {@link Numbers} interface
     */
    private final Numbers testObj;

    /*
     * test data used in tests
     */
    private final NumbersData testData;

    /**
     * Constructor that initializes test instances.
     */
    Numbers_3_sum_recursion_Tests() {
        this.testObj = Numbers.getInstance();
        this.testData = new NumbersData();
    }

    // ---------------------------------------------------------
    // REGULAR TESTS
    // ---------------------------------------------------------

    @Test @Order(300)
    void test300_sum_recursion_regular() {
        assertEquals(30L, testObj.sum_recursive(testData.getArr("numb"), 0));
    }

    @Test @Order(301)
    void test301_sum_recursion_regular() {
        assertEquals(50L, testObj.sum_recursive(testData.getArr("numb_1"), 0));
    }

    @Test @Order(302)
    void test302_sum_recursion_regular() {
        // Ursprünglich falsch: 10984
        // Richtig: 1234 + 2838 + 2420 + 1 + 3 + 5 = 6501
        assertEquals(6501L, testObj.sum_recursive(testData.getArr("numb_2"), 0));
    }

    @Test @Order(303)
    void test303_sum_recursion_regular() {
        // Ursprünglich falsch: 141466
        // Richtig: 50000 + 30012 + 999 + 1 = 81012
        assertEquals(81012L, testObj.sum_recursive(testData.getArr("numb_3"), 0));
    }

    // ---------------------------------------------------------
    // CORNER CASES
    // ---------------------------------------------------------

    @Test @Order(310)
    void test310_sum_recursion_corner_empty_array() {
        assertEquals(0L, testObj.sum_recursive(new int[]{}, 0));
        assertEquals(0L, testObj.sum_recursive(new int[0], 0));

        int[] one = {1};
        assertEquals(1L, testObj.sum_recursive(one, 0));
    }

    @Test @Order(320)
    void test320_sum_recursion_corner_big_array() {
        int big = 3600;  // recursive safe limit
        int[] arr = new int[big];
        for (int i = 0; i < big; i++) arr[i] = 1;

        assertEquals(big, testObj.sum_recursive(arr, 0));
    }

    @Test @Order(321)
    void test321_sum_recursion_corner_big_array_number_series() {
        int big = 3600;
        int[] arr = new int[big];
        for (int i = 0; i < big; i++) arr[i] = i;

        long expected = (long) big * (big - 1) / 2;
        assertEquals(expected, testObj.sum_recursive(arr, 0));
    }

    // ---------------------------------------------------------
    // EXCEPTIONS
    // ---------------------------------------------------------

    @Test @Order(340)
    void test340_sum_recursion_exception_null_arg() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> testObj.sum_recursive(null, 0)
        );

        assertEquals("illegal argument: null", ex.getMessage());
    }
}
