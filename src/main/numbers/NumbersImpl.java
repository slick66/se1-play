package numbers;

import java.util.*;

public class NumbersImpl implements Numbers {

    // Aufgabe 1
    @Override
    public long sum(int[] numbers) {
        if (numbers == null) throw new IllegalArgumentException("illegal argument: null");
        return Arrays.stream(numbers).asLongStream().sum();
    }

    // Aufgabe 2
    @Override
    public long sum_positive_even_numbers(int[] numbers) {
        if (numbers == null) throw new IllegalArgumentException("illegal argument: null");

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
        if (numbers == null) throw new IllegalArgumentException("illegal argument: null");
        if (i >= numbers.length) return 0;
        return numbers[i] + sum_recursive(numbers, i + 1);
    }

    // Aufgabe 4
    @Override
    public int findFirst(int[] numbers, int x) {
        if (numbers == null) throw new IllegalArgumentException("illegal argument: null");

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) return i;
        }
        return -1;
    }

    // Aufgabe 5
    @Override
    public int findLast(int[] numbers, int x) {
        if (numbers == null) throw new IllegalArgumentException("illegal argument: null");

        for (int i = numbers.length - 1; i >= 0; i--) {
            if (numbers[i] == x) return i;
        }
        return -1;
    }

    // Aufgabe 6
    @Override
    public List<Integer> findAll(int[] numbers, int x) {
        if (numbers == null) throw new IllegalArgumentException("illegal argument: null");

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) result.add(i);
        }
        return result;
    }

    // Aufgabe 7 – Paare mit gegebener Summe
    @Override
    public Set<Pair> findSums(int[] numbers, int sum) {
        if (numbers == null) throw new IllegalArgumentException("illegal argument: null");

        Set<Pair> result = new HashSet<>();
        Map<Integer, Integer> countMap = new HashMap<>();

        for (int num : numbers) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        for (int num : numbers) {
            int complement = sum - num;

            if (countMap.containsKey(complement)) {
                int countNum = countMap.get(num);
                int countComp = countMap.get(complement);

                if (num == complement) {
                    if (countNum >= 2) {
                        result.add(new Pair(num, num));
                    }
                } else {
                    if (countNum > 0 && countComp > 0) {
                        int a = Math.min(num, complement);
                        int b = Math.max(num, complement);
                        result.add(new Pair(a, b));
                    }
                }
            }
        }

        return result;
    }

    // ✅ Aufgabe 8 – Kombinationen mit Zielsumme (inkl. 8b-Optimierung)
    @Override
    public Set<Set<Integer>> findAllSums(int[] numbers, int sum) {
        if (numbers == null) throw new IllegalArgumentException("illegal argument: null");

        int[] sorted = numbers.clone();
        Arrays.sort(sorted); // für Duplikatsvermeidung

        boolean hasNegative = Arrays.stream(sorted).anyMatch(x -> x < 0);

        Set<List<Integer>> unique = new HashSet<>();
        List<Integer> current = new ArrayList<>();
        findAllSumsHelper(sorted, sum, 0, current, unique, hasNegative);

        // Konvertiere zu Set<Set<Integer>> für Rückgabe
        Set<Set<Integer>> result = new HashSet<>();
        for (List<Integer> list : unique) {
            result.add(new HashSet<>(list));
        }
        return result;
    }

    private void findAllSumsHelper(int[] nums, int target, int index,
                                   List<Integer> current, Set<List<Integer>> result, boolean hasNegative) {
        if (target == 0) {
            List<Integer> combination = new ArrayList<>(current);
            Collections.sort(combination); // Wichtig für Duplikatsprüfung
            result.add(combination);
            return;
        }

        if (index >= nums.length) return;
        if (!hasNegative && target < 0) return;

        // Einschließen
        current.add(nums[index]);
        findAllSumsHelper(nums, target - nums[index], index + 1, current, result, hasNegative);
        current.remove(current.size() - 1);

        // Ausschließen – gleiche Zahlen überspringen (Dupes skippen)
        int next = index + 1;
        while (next < nums.length && nums[next] == nums[index]) {
            next++;
        }
        findAllSumsHelper(nums, target, next, current, result, hasNegative);
    }

    // Singleton-Zugriff
    public static Numbers getInstance() {
        return new NumbersImpl();
    }
}
