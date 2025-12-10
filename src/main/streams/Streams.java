package streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Stream;

import application.Runner;

/**
 * Public interface with functions for the <i>"b2-streams"</i> assignment.
 */
public interface Streams {

    Stream<Integer> tenRandomNumbers();

    Stream<Integer> tenEvenRandomNumbers();

    Stream<Integer> tenSortedEvenRandomNumbers();

    // Korrekt implementierter prime3-Filter für dreistellige Primzahlen
    static Map<String, Function<Integer, Boolean>> filterFunctions = Map.of(
        "even", n -> n % 2 == 0,
        "div3", n -> n % 3 == 0,
        "prime3", n -> {
            if (n < 100 || n > 999) return false;
            if (n <= 1) return false;
            if (n == 2 || n == 3) return true;
            if (n % 2 == 0 || n % 3 == 0) return false;
            for (int i = 5; i * i <= n; i += 6) {
                if (n % i == 0 || n % (i + 2) == 0) return false;
            }
            return true;
        }
    );

    List<Integer> filteredNumbers(String filter, int limit);

    static final List<String> names = List.of(
        "Hendricks", "Raymond", "Pena", "Gonzalez", "Nielsen", "Hamilton",
        "Graham", "Gill", "Vance", "Howe", "Ray", "Talley", "Brock", "Hall",
        "Gomez", "Bernard", "Witt", "Joyner", "Rutledge", "Petty", "Strong",
        "Soto", "Duncan", "Lott", "Case", "Richardson", "Crane", "Cleveland",
        "Casey", "Buckner", "Hardin", "Marquez", "Navarro"
    );

    List<String> filteredNames(List<String> names, String regex);

    List<String> sortedNames(List<String> names, int limit);

    List<String> sortedNamesByLength(List<String> names);

    class Order {
        private final String article;
        private final long units;
        private final long unitPrice;

        public Order(String description, long units, long unitPrice) {
            this.article = description;
            this.units = units;
            this.unitPrice = unitPrice;
        }

        public String article() { return article; }
        public long units() { return units; }
        public long unitPrice() { return unitPrice; }

        @Override
        public String toString() {
            return String.format("%-7s %dx %4d = %6d", article + ",", units, unitPrice, units * unitPrice);
        }
    }

    static final List<Order> orders = List.of(
        new Order("Becher", 2,  199),
        new Order("Tasse",  7,  249),
        new Order("Stift",  4,   49),
        new Order("Vase",   2,  999),
        new Order("Kanne",  5, 1499),
        new Order("Lampe",  2, 1999),
        new Order("Messer", 6,  789)
    );

    long calculateOrderValue(List<Order> orders);

    List<Order> sortOrdersByValue(List<Order> orders);

    // WICHTIG: Nur EINE getInstance()-Methode!
    static Streams getInstance() {
        return new StreamsImpl();
    }

    static Runner createRunner(Streams streams) {
        return new StreamsRunner(streams);
    }
}