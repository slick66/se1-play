package numbers;

import java.util.*;
import java.util.stream.Collectors;

import numbers.Numbers.Pair;


/**
 * Hamcrest matcher and other helper functions.
 */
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
    public static boolean matchIgnoreOrder(int[][] expected, Collection<Pair> actual) {
        // Normalisiere erwartete Paare (a,b) → (min, max)
        List<List<Integer>> expectedPairs = Arrays.stream(expected)
            .filter(arr -> arr != null && arr.length == 2)
            .map(arr -> normalizePair(arr[0], arr[1]))
            .collect(Collectors.toCollection(ArrayList::new));

        // Normalisiere tatsächliche Paare aus Collection<Pair>
        List<List<Integer>> actualPairs = actual.stream()
            .map(p -> normalizePair(p.a(), p.b()))
            .collect(Collectors.toCollection(ArrayList::new));

        // Beide Listen müssen die gleiche Größe und gleiche Inhalte (inkl. Duplikate) haben
        Collections.sort(expectedPairs, Comparator.comparingInt((List<Integer> l) -> l.get(0)).thenComparingInt(l -> l.get(1)));
        Collections.sort(actualPairs, Comparator.comparingInt((List<Integer> l) -> l.get(0)).thenComparingInt(l -> l.get(1)));

        return expectedPairs.equals(actualPairs);
    }

    /**
     * Matcher für 2D-int-Arrays gegen Set von Sets.
     */
    public static boolean matchIgnoreOrder(int[][] expected, Set<Set<Integer>> actual) {
        List<List<Integer>> exp = Arrays.stream(expected)
            .map(arr -> Arrays.stream(arr).boxed().collect(Collectors.toList()))
            .collect(Collectors.toList());

        boolean result = exp.size() == actual.size();
        if (result) {
            for (Set<Integer> act : actual) {
                boolean found = false;
                for (int i = 0; !found && i < exp.size(); i++) {
                    List<Integer> ex = exp.get(i);
                    found = act.size() == ex.size()
                        && act.containsAll(ex)
                        && ex.containsAll(act);
                }
                result = result && found;
            }
        }
        return result;
    }

    /**
     * Hilfsfunktion, um ein Paar (a,b) in normalisierter Reihenfolge zurückzugeben.
     * z. B. (5,1) → [1,5], (3,3) → [3,3]
     */
    private static List<Integer> normalizePair(int a, int b) {
        return a <= b ? List.of(a, b) : List.of(b, a);
    }
}
