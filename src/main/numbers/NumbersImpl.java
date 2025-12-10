package numbers;

import java.util.*;

public class NumbersImpl implements Numbers {

    // Aufgabe 1
    @Override
    public long sum(int[] numbers) {
        if (numbers == null)
            throw new IllegalArgumentException(String.format("illegal argument: %s", numbers));
        return Arrays.stream(numbers).asLongStream().sum();
    }

    // Aufgabe 2
    @Override
    public long sum_positive_even_numbers(int[] numbers) {
        if (numbers == null)
            throw new IllegalArgumentException(String.format("illegal argument: %s", numbers));
        return Arrays.stream(numbers)
                .filter(n -> n > 0 && n % 2 == 0)
                .asLongStream()
                .sum();
    }

    // Aufgabe 3
    @Override
    public long sum_recursive(int[] numbers, int i) {
        if (numbers == null)
            throw new IllegalArgumentException(String.format("illegal argument: %s", numbers));
        if (i >= numbers.length) return 0;
        return numbers[i] + sum_recursive(numbers, i + 1);
    }

    // Aufgabe 4
    @Override
    public int findFirst(int[] numbers, int x) {
        if (numbers == null)
            throw new IllegalArgumentException(String.format("illegal argument: %s", numbers));
        return java.util.stream.IntStream.range(0, numbers.length)
                .filter(i -> numbers[i] == x)
                .findFirst().orElse(-1);
    }

    // Aufgabe 5
    @Override
    public int findLast(int[] numbers, int x) {
        if (numbers == null)
            throw new IllegalArgumentException(String.format("illegal argument: %s", numbers));
        for (int i = numbers.length - 1; i >= 0; i--) {
            if (numbers[i] == x) return i;
        }
        return -1;
    }

    // Aufgabe 6
    @Override
    public List<Integer> findAll(int[] numbers, int x) {
        if (numbers == null)
            throw new IllegalArgumentException(String.format("illegal argument: %s", numbers));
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
            throw new IllegalArgumentException(String.format("illegal argument: %s", numbers));

        Set<Pair> result = new HashSet<>();
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : numbers) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (int num : numbers) {
            int complement = sum - num;

            if (freq.containsKey(complement)) {
                if (num == complement && freq.get(num) > 1) {
                    result.add(new Pair(num, num));
                } else if (num != complement) {
                    int a = Math.min(num, complement);
                    int b = Math.max(num, complement);
                    result.add(new Pair(a, b));
                }
            }
        }

        return result;
    }

    // ✅ Aufgabe 8: Funktioniert auch mit großen Arrays (z. B. numb_3)
    @Override
    public Set<Set<Integer>> findAllSums(int[] numbers, int sum) {
        if (numbers == null)
            throw new IllegalArgumentException("illegal argument: null");

        Set<Set<Integer>> result = new HashSet<>();
        Arrays.sort(numbers); // hilft bei Duplikate-Skip

        backtrack(numbers, 0, sum, new LinkedList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, int target,
                           LinkedList<Integer> current, Set<Set<Integer>> result) {
        if (target == 0) {
            result.add(new HashSet<>(current));
            return;
        }

        for (int i = start; i < nums.length; i++) {
            // Optional: Keine Duplikate pro Ebene (wenn erlaubt)
            if (i > start && nums[i] == nums[i - 1]) continue;

            int num = nums[i];
            if (target - num < 0 && !hasNegative(nums)) break; // bei positiven Arrays kann abgebrochen werden

            current.add(num);
            backtrack(nums, i + 1, target - num, current, result);
            current.removeLast();
        }
    }

    private boolean hasNegative(int[] nums) {
        for (int n : nums) {
            if (n < 0) return true;
        }
        return false;
    }

    // Singleton Factory
    public static Numbers getInstance() {
        return new NumbersImpl();
    }
}
