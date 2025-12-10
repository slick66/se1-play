package numbers;

import java.util.Collection;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import numbers.Numbers.Pair;

/**
 * Test class for the method {@code Set<Pair> findSums(int[] numbers, int sum)}.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Numbers_7a_find_sums_Tests {

    private final Numbers testObj;

    private final int[] numb_1;
    private final int[] numb_2;
    private final int[] numb_3;

    public Numbers_7a_find_sums_Tests() {
        this.testObj = Numbers.getInstance();
        var data = new NumbersData();
        this.numb_1 = data.getArr("numb_1");   // [10, 20, 8, 7, 5]
        this.numb_2 = data.getArr("numb_2");   // [1234, 2838, 2420, 1, 3, 5]
        this.numb_3 = data.getArr("numb_3");   // [50000, 30012, 999, 1]
    }

    @Test @Order(700)
    void test700_find_sums_in_numb_1_sum_15() {
        Collection<Pair> actual = testObj.findSums(numb_1, 15);
        int[][] expected = {{10, 5}, {8, 7}};
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(701)
    void test701_find_sums_in_numb_1_sum_28() {
        Collection<Pair> actual = testObj.findSums(numb_1, 28);
        int[][] expected = {{20, 8}};
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(702)
    void test702_find_sums_in_numb_1_sum_100() {
        Collection<Pair> actual = testObj.findSums(numb_1, 100);
        int[][] expected = {};  // kein Treffer
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(703)
    void test703_find_sums_in_numb_2_sum_1237() {
        Collection<Pair> actual = testObj.findSums(numb_2, 1237);
        int[][] expected = {{1234, 3}};
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(704)
    void test704_find_sums_in_numb_2_sum_6() {
        Collection<Pair> actual = testObj.findSums(numb_2, 6);
        int[][] expected = {{1, 5}};  // {3, 3} nicht erlaubt, da 3 nur einmal vorkommt
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(705)
    void test705_find_sums_in_numb_3_sum_80001() {
        Collection<Pair> actual = testObj.findSums(numb_3, 80001);
        int[][] expected = {};  // kein gültiges Paar
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(706)
    void test706_find_sums_in_numb_3_sum_80012() {
        Collection<Pair> actual = testObj.findSums(numb_3, 80012);
        int[][] expected = {{50000, 30012}};
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(720)
    void test720_find_sums_exception_null_arg() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
            () -> testObj.findSums(null, 0));
        assertEquals("illegal argument: null", ex.getMessage());
    }
}
