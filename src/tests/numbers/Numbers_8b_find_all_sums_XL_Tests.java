package numbers;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Test class of an instance that implements the {@link Numbers} interface.
 * Method under test: {@code Set<Set<Integer>> findAllSums(int[] numbers, int sum)}.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Numbers_8b_find_all_sums_XL_Tests {

    private final Numbers testObj;

    // Testdaten
    private final int[] nbr_2;
    private final int[] nbr_2_225;
    private final int[] nbr_2_225_463;
    private final int[] nbr_2_225_463_286;
    private final int[] nbr_2_225_463_286_569;
    private final int[] nbr_2_225_463_286_569_384;
    private final int[] nbr_2_225_463_286_569_384_9;
    private final int[] numb_3;

    public Numbers_8b_find_all_sums_XL_Tests() {
        this.testObj = Numbers.getInstance();
        var data = new NumbersData();
        int[] numb_2 = data.getArr("numb_2");
        this.numb_3 = data.getArr("numb_3");

        this.nbr_2                          = limit(numb_2, 24);
        this.nbr_2_225                       = addNumbers(nbr_2, 225);
        this.nbr_2_225_463                   = addNumbers(nbr_2, 225, 463);
        this.nbr_2_225_463_286               = addNumbers(nbr_2, 225, 463, 286);
        this.nbr_2_225_463_286_569           = addNumbers(nbr_2, 225, 463, 286, 569);
        this.nbr_2_225_463_286_569_384       = addNumbers(nbr_2, 225, 463, 286, 569, 384);
        this.nbr_2_225_463_286_569_384_9     = addNumbers(nbr_2, 225, 463, 286, 569, 384, 9);
    }

    private int[] limit(int[] arr, int lim) {
        List<Integer> list = new ArrayList<>();
        Collections.addAll(list, Arrays.stream(arr).boxed().limit(lim).toArray(Integer[]::new));
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    private int[] addNumbers(int[] arr, int... extras) {
        List<Integer> list = new ArrayList<>();
        Collections.addAll(list, Arrays.stream(arr).boxed().toArray(Integer[]::new));
        Collections.addAll(list, Arrays.stream(extras).boxed().toArray(Integer[]::new));
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test @Order(824) void test824_find_all_sums_XL_24_numbers() {
        var actual = testObj.findAllSums(nbr_2, 999);
        int[][] expected = {};
        assertEquals(expected.length, actual.size());
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(825) void test825_find_all_sums_XL_25_numbers() {
        var actual = testObj.findAllSums(nbr_2_225, 999);
        int[][] expected = {};
        assertEquals(expected.length, actual.size());
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(826) void test826_find_all_sums_XL_26_numbers() {
        var actual = testObj.findAllSums(nbr_2_225_463, 999);
        int[][] expected = {};
        assertEquals(expected.length, actual.size());
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(827) void test827_find_all_sums_XL_27_numbers() {
        var actual = testObj.findAllSums(nbr_2_225_463_286, 999);
        int[][] expected = {};
        assertEquals(expected.length, actual.size());
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(828) void test828_find_all_sums_XL_28_numbers() {
        var actual = testObj.findAllSums(nbr_2_225_463_286_569, 999);
        int[][] expected = {};
        assertEquals(expected.length, actual.size());
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(829) void test829_find_all_sums_XL_29_numbers() {
        var actual = testObj.findAllSums(nbr_2_225_463_286_569_384, 999);
        int[][] expected = {};
        assertEquals(expected.length, actual.size());
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(830) void test830_find_all_sums_XL_30_numbers() {
        var actual = testObj.findAllSums(nbr_2_225_463_286_569_384_9, 999);
        int[][] expected = {};
        assertEquals(expected.length, actual.size());
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(840) void test840_find_all_sums_XL_numb_3_999() {
        var actual = testObj.findAllSums(numb_3, 999);
        int[][] expected = {{999}};
        assertEquals(expected.length, actual.size());
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }

    @Test @Order(841) void test841_find_all_sums_XL_numb_3_1000() {
        var actual = testObj.findAllSums(numb_3, 1000);
        int[][] expected = {{999, 1}};
        assertEquals(expected.length, actual.size());
        assertTrue(Matchers.matchIgnoreOrder(expected, actual));
    }
}