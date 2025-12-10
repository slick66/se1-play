package streams;

import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Stream;

public class StreamsImpl implements Streams {

    private static final Random RANDOM = new Random();

    @Override
    public Stream<Integer> tenRandomNumbers() {
        return RANDOM.ints(10, 0, 1000).boxed();
    }

    @Override
    public Stream<Integer> tenEvenRandomNumbers() {
        return RANDOM.ints(0, 1000)
                     .filter(n -> n % 2 == 0)
                     .limit(10)
                     .boxed();
    }

    @Override
    public Stream<Integer> tenSortedEvenRandomNumbers() {
        return tenEvenRandomNumbers().sorted();
    }

    @Override
    public List<Integer> filteredNumbers(String filter, int limit) {
        if (filter == null || filter.isBlank()) {
            throw new IllegalArgumentException("filter null, empty or unknown: \"" + filter + "\"");
        }
        Function<Integer, Boolean> func = Streams.filterFunctions.get(filter);
        if (func == null) {
            throw new IllegalArgumentException("filter null, empty or unknown: \"" + filter + "\"");
        }
        if (limit < 0) {
            throw new IllegalArgumentException("negative limit: " + limit);
        }
        return RANDOM.ints(0, 1000)
                     .filter(func::apply)
                     .limit(limit)
                     .boxed()
                     .toList();
    }

    @Override
    public List<String> filteredNames(List<String> names, String regex) {
        if (names == null || regex == null) {
            throw new IllegalArgumentException("names or regex argument is null.");
        }
        return names.stream()
                    .filter(name -> name.matches(regex))
                    .toList();
    }

    @Override
    public List<String> sortedNames(List<String> names, int limit) {
        if (names == null) {
            throw new IllegalArgumentException("names argument is null.");
        }
        if (limit < 0) {
            throw new IllegalArgumentException("limit argument is negative: " + limit + ".");
        }
        if (limit == 0) {
            return List.of();
        }
        return names.stream()
                    .sorted()
                    .limit(limit)
                    .toList();
    }

    @Override
    public List<String> sortedNamesByLength(List<String> names) {
        if (names == null) {
            throw new IllegalArgumentException("names argument is null.");
        }
        return names.stream()
                    .sorted(Comparator.comparingInt(String::length)
                                      .thenComparing(Comparator.naturalOrder()))
                    .toList();
    }

    // KORREKT: Exception bei null!
    @Override
    public long calculateOrderValue(List<Streams.Order> orders) {
        if (orders == null) {
            throw new IllegalArgumentException("orders argument is null.");
        }
        return orders.stream()
                     .mapToLong(o -> o.units() * o.unitPrice())
                     .sum();
    }

    @Override
    public List<Streams.Order> sortOrdersByValue(List<Streams.Order> orders) {
        if (orders == null) {
            return List.of();
        }
        return orders.stream()
                     .sorted(Comparator.comparingLong((Streams.Order o) ->
                         o.units() * o.unitPrice()).reversed())
                     .toList();
    }
}