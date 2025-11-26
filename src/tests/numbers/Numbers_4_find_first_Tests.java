package numbers;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the method {@code int findFirst(int[] numbers, int x)}.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Numbers_4_find_first_Tests {

    private final Numbers testObj;

    private final int[] numb;
    private final int[] numb_1;
    private final int[] numb_2;
    private final int[] numb_3;

    public Numbers_4_find_first_Tests() {
        this.testObj = Numbers.getInstance();
        var data = new NumbersData();
        this.numb = data.getArr("numb");       // [1, 2, 3, 4, 5, 6, 9]
        this.numb_1 = data.getArr("numb_1");   // [10, 20, 8, 7, 5]
        this.numb_2 = data.getArr("numb_2");   // [1234, 2838, 2420, 1, 3, 5]
        this.numb_3 = data.getArr("numb_3");   // [50000, 30012, 999, 1]
    }

    @Test @Order(400)
    void test400_find_first_in_numb() {
        assertEquals(0, testObj.findFirst(numb, 1));
        assertEquals(3, testObj.findFirst(numb, 4));
        assertEquals(6, testObj.findFirst(numb, 9));
        assertEquals(-1, testObj.findFirst(numb, 99));
    }

    @Test @Order(401)
    void test401_find_first_in_numb_1() {
        assertEquals(0, testObj.findFirst(numb_1, 10));
        assertEquals(3, testObj.findFirst(numb_1, 7));
        assertEquals(-1, testObj.findFirst(numb_1, 100));
    }

    @Test @Order(402)
    void test402_find_first_in_numb_2() {
        assertEquals(0, testObj.findFirst(numb_2, 1234));
        assertEquals(2, testObj.findFirst(numb_2, 2420));
        assertEquals(5, testObj.findFirst(numb_2, 5));
        assertEquals(-1, testObj.findFirst(numb_2, 9999));
    }

    @Test @Order(403)
    void test403_find_first_in_numb_3() {
        assertEquals(0, testObj.findFirst(numb_3, 50000));
        assertEquals(1, testObj.findFirst(numb_3, 30012));
        assertEquals(3, testObj.findFirst(numb_3, 1));
        assertEquals(-1, testObj.findFirst(numb_3, 42));
    }

    @Test @Order(410)
    void test410_find_first_corner_empty_array() {
        int[] empty = {};
        assertEquals(-1, testObj.findFirst(empty, 0));
        assertEquals(-1, testObj.findFirst(new int[0], 5));
    }

    @Test @Order(411)
    void test411_find_first_corner_one_element() {
        int[] one = {7};
        assertEquals(0, testObj.findFirst(one, 7));
        assertEquals(-1, testObj.findFirst(one, 1));
    }

    @Test @Order(420)
    void test420_find_first_large_array() {
        int size = 1_000_000;
        int[] large = new int[size];
        for (int i = 0; i < size; i++) {
            large[i] = i;
        }
        assertEquals(0, testObj.findFirst(large, 0));
        assertEquals(123, testObj.findFirst(large, 123));
        assertEquals(size - 1, testObj.findFirst(large, size - 1));
        assertEquals(-1, testObj.findFirst(large, -1));
    }

    @Test @Order(430)
    void test430_find_first_exception_null_array() {
        var ex = assertThrows(IllegalArgumentException.class, () -> testObj.findFirst(null, 5));
        assertEquals("illegal argument: null", ex.getMessage());
    }
}
