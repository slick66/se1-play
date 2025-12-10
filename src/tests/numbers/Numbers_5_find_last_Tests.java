package numbers;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the method {@code int findLast(int[] numbers, int x)}.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Numbers_5_find_last_Tests {

    private final Numbers testObj;

    private final int[] numb;
    private final int[] numb_1;
    private final int[] numb_2;
    private final int[] numb_3;

    public Numbers_5_find_last_Tests() {
        this.testObj = Numbers.getInstance();
        var data = new NumbersData();
        this.numb = data.getArr("numb");       // [1, 2, 3, 4, 5, 6, 9]
        this.numb_1 = data.getArr("numb_1");   // [10, 20, 8, 7, 5]
        this.numb_2 = data.getArr("numb_2");   // [1234, 2838, 2420, 1, 3, 5]
        this.numb_3 = data.getArr("numb_3");   // [50000, 30012, 999, 1]
    }

    // --- REGULAR CASES ---

    @Test @Order(500)
    void test500_find_last_numb() {
        assertEquals(6, testObj.findLast(numb, 9));  // letzter Eintrag
        assertEquals(3, testObj.findLast(numb, 4));
        assertEquals(4, testObj.findLast(numb, 5));
        assertEquals(-1, testObj.findLast(numb, 99));
    }

    @Test @Order(501)
    void test501_find_last_numb_1() {
        assertEquals(0, testObj.findLast(numb_1, 10));
        assertEquals(4, testObj.findLast(numb_1, 5));
        assertEquals(3, testObj.findLast(numb_1, 7));
        assertEquals(-1, testObj.findLast(numb_1, 100));
    }

    @Test @Order(502)
    void test502_find_last_numb_2() {
        assertEquals(5, testObj.findLast(numb_2, 5));
        assertEquals(1, testObj.findLast(numb_2, 2838));
        assertEquals(4, testObj.findLast(numb_2, 3));
        assertEquals(-1, testObj.findLast(numb_2, 999));
    }

    @Test @Order(503)
    void test503_find_last_numb_3() {
        assertEquals(3, testObj.findLast(numb_3, 1));
        assertEquals(0, testObj.findLast(numb_3, 50000));
        assertEquals(1, testObj.findLast(numb_3, 30012));
        assertEquals(-1, testObj.findLast(numb_3, 42));
    }

    // --- CORNER CASES ---

    @Test @Order(510)
    void test510_find_last_corner_empty_array() {
        int[] empty = {};
        assertEquals(-1, testObj.findLast(empty, 0));
    }

    @Test @Order(511)
    void test511_find_last_corner_one_element() {
        int[] one = {7};
        assertEquals(0, testObj.findLast(one, 7));
        assertEquals(-1, testObj.findLast(one, 3));
    }

    @Test @Order(520)
    void test520_find_last_corner_big_array() {
        int size = 1_000_000;
        int[] big = new int[size];
        for (int i = 0; i < size; i++) {
            big[i] = i;
        }

        assertEquals(0, testObj.findLast(big, 0));
        assertEquals(123, testObj.findLast(big, 123));
        assertEquals(size - 1, testObj.findLast(big, size - 1));
        assertEquals(-1, testObj.findLast(big, -1));
    }

    // --- EXCEPTION CASE ---

    @Test @Order(530)
    void test530_find_last_exception_null_arg() {
        var ex = assertThrows(IllegalArgumentException.class, () -> testObj.findLast(null, 1));
        assertEquals("illegal argument: null", ex.getMessage());
    }
}
