package numbers;

import java.util.List;
import java.util.Set;

import application.Runner;

public interface Numbers {

    long sum(int[] numbers);

    long sum_positive_even_numbers(int[] numbers);

    long sum_recursive(int[] numbers, int i);

    int findFirst(int[] numbers, int x);

    int findLast(int[] numbers, int x);

    List<Integer> findAll(int[] numbers, int x);

    record Pair(int a, int b) {
        public String toString() { return String.format("(%d,%d)", a, b); }
    }

    Set<Pair> findSums(int[] numbers, int sum);

    Set<Set<Integer>> findAllSums(int[] numbers, int sum);

    // ✅ WICHTIG: Diese Zeile stellt sicher,
    //    dass NumbersImpl wirklich benutzt wird!
    static Numbers getInstance() {
        return new NumbersImpl();
    }

    static Runner createRunner(Numbers numbers) {
        return new NumbersRunner(numbers);
    }
}
