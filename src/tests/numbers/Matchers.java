package numbers;

import java.util.*;
import java.util.stream.Collectors;

public class Matchers {

    /**
     * Matcher für beliebige Collections (z. B. List<Integer>), ignoriert Reihenfolge.
     */
    public static <T> boolean matchIgnoreOrder(Collection<T> expected, Collection<T> actual) {
        return expected.size() == actual.size()
            && expected.containsAll(actual)
            && actual.containsAll(expected);
    }

    /**
     * Matcher für Paare (a,b) aus int[][] gegen Collection<Pair>,
     * behandelt (a,b) und (b,a) als gleich, zählt Duplikate korrekt.
     */
    public static boolean matchIgnoreOrder(int[][] expected, Collection<Numbers.Pair> actual) {
        List<List<Integer>> expectedPairs = Arrays.stream(expected)
            .filter(arr -> arr != null && arr.length == 2)
            .map(arr -> normalizePair(arr[0], arr[1]))
            .collect(Collectors.toList());

        List<List<Integer>> actualPairs = actual.stream()
            .map(p -> normalizePair(p.a(), p.b()))
            .collect(Collectors.toList());

        Comparator<List<Integer>> cmp = Comparator
            .comparing((List<Integer> l) -> l.get(0))
            .thenComparing(l -> l.get(1));

        expectedPairs.sort(cmp);
        actualPairs.sort(cmp);

        return expectedPairs.equals(actualPairs);
    }

    /**
     * Matcher für 2D-int-Arrays gegen Set von Sets.
     */
    public static boolean matchIgnoreOrder(int[][] expected, Set<Set<Integer>> actual) {
        if (expected == null || actual == null) return false;

        Set<Set<Integer>> expectedSets = Arrays.stream(expected)
            .map(arr -> Arrays.stream(arr).boxed().collect(Collectors.toSet()))
            .collect(Collectors.toSet());

        return expectedSets.equals(actual);
    }

    private static List<Integer> normalizePair(int a, int b) {
        return a <= b ? List.of(a, b) : List.of(b, a);
    }
}
