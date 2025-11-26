package numbers;

import java.util.*;

public class NumbersImpl implements Numbers {

    // Aufgabe 1
    @Override
    public long sum(int[] numbers) {
        if (numbers == null)
            throw new IllegalArgumentException("illegal argument: null");
        return Arrays.stream(numbers).asLongStream().sum();
    }

    // ✅ Aufgabe 2 – korrigierte Version
    @Override
public long sum_positive_even_numbers(int[] numbers) {
    if (numbers == null)
        throw new IllegalArgumentException("illegal argument: null");

    long result = 0;
    for (int num : numbers) {
        if (num > 0 && num % 2 == 0) {
            result += num;
        }
    }
    return result;
}


    // Aufgabe 3
    @Override
    public long sum_recursive(int[] numbers, int i) {
        if (numbers == null)
            throw new IllegalArgumentException("illegal argument: null");
        if (i >= numbers.length) return 0;
        return numbers[i] + sum_recursive(numbers, i + 1);
    }

    // Aufgabe 4
    @Override
    public int findFirst(int[] numbers, int x) {
        if (numbers == null)
            throw new IllegalArgumentException("illegal argument: null");
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) return i;
        }
        return -1;
    }

    // Aufgabe 5
    @Override
    public int findLast(int[] numbers, int x) {
        if (numbers == null)
            throw new IllegalArgumentException("illegal argument: null");
        for (int i = numbers.length - 1; i >= 0; i--) {
            if (numbers[i] == x) return i;
        }
        return -1;
    }

    // Aufgabe 6
    @Override
    public List<Integer> findAll(int[] numbers, int x) {
        if (numbers == null)
            throw new IllegalArgumentException("illegal argument: null");

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) result.add(i);
        }
        return result;
    }

    // Aufgabe 7
    @Override
    public Set<Pair> findSums(int[] numbers, int sum) {
        if (numbers == null)
            throw new IllegalArgumentException("illegal argument: null");

        Set<Pair> result = new HashSet<>();
        Set<Integer> seen = new HashSet<>();

        for (int num : numbers) {
            int other = sum - num;
            if (seen.contains(other)) {
                int a = Math.min(num, other);
                int b = Math.max(num, other);
                result.add(new Pair(a, b));
            }
            seen.add(num);
        }

        return result;
    }

    // Aufgabe 8
    @Override
    public Set<Set<Integer>> findAllSums(int[] numbers, int sum) {
        if (numbers == null)
            throw new IllegalArgumentException("illegal argument: null");

        Set<Set<Integer>> result = new HashSet<>();
        findCombos(numbers, sum, 0, new HashSet<>(), result);
        return result;
    }

    private void findCombos(int[] nums, int target, int index, Set<Integer> current, Set<Set<Integer>> result) {
        if (target == 0) {
            result.add(new HashSet<>(current));
            return;
        }
        if (target < 0 || index >= nums.length) return;

        // include
        current.add(nums[index]);
        findCombos(nums, target - nums[index], index + 1, current, result);
        current.remove(nums[index]);

        // skip
        findCombos(nums, target, index + 1, current, result);
    }

    // Singleton-Zugriff (für getInstance)
    public static Numbers getInstance() {
        return new NumbersImpl();
    }
}
