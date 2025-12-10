package numbers;

import java.util.Set;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the method {@code List<Integer> findAll(int[] numbers, int x)}.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Numbers_6_find_all_Tests {

    private final Numbers testObj;

    private final int[] numb;
    private final int[] numb_1;
    private final int[] numb_2;

    public Numbers_6_find_all_Tests() {
        this.testObj = Numbers.getInstance();
        var data = new NumbersData();
        this.numb = data.getArr("numb");       // [1, 2, 3, 4, 5, 6, 9]
        this.numb_1 = data.getArr("numb_1");   // [10, 20, 8, 7, 5]
        this.numb_2 = data.getArr("numb_2");   // [1234, 2838, 2420, 1, 3, 5]
    }

    @Test @Order(600)
    void test600_find_all_in_numb() {
        var actual = testObj.findAll(numb, 4);
        assertTrue(Matchers.matchIgnoreOrder(Set.of(3), actual));

        actual = testObj.findAll(numb, 1);
        assertTrue(Matchers.matchIgnoreOrder(Set.of(0), actual));

        actual = testObj.findAll(numb, 9);
        assertTrue(Matchers.matchIgnoreOrder(Set.of(6), actual));
    }

    @Test @Order(601)
    void test601_find_all_in_numb_1() {
        var actual = testObj.findAll(numb_1, 10);
        assertTrue(Matchers.matchIgnoreOrder(Set.of(0), actual));

        actual = testObj.findAll(numb_1, 5);
        assertTrue(Matchers.matchIgnoreOrder(Set.of(4), actual));
    }

    @Test @Order(602)
    void test602_find_all_in_numb_2() {
        var actual = testObj.findAll(numb_2, 5);
        assertTrue(Matchers.matchIgnoreOrder(Set.of(5), actual));

        actual = testObj.findAll(numb_2, 2838);
        assertTrue(Matchers.matchIgnoreOrder(Set.of(1), actual));
    }

    @Test @Order(603)
    void test603_find_all_not_present() {
        assertTrue(testObj.findAll(numb, 99).isEmpty());
        assertTrue(testObj.findAll(numb_1, -1).isEmpty());
        assertTrue(testObj.findAll(numb_2, 9999).isEmpty());
    }

    @Test @Order(640)
    void test640_find_all_exception_null_arg() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> testObj.findAll(null, 0)
        );
        assertEquals("illegal argument: null", ex.getMessage());
    }
}
