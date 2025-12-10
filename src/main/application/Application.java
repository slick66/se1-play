package application;

import numbers.Numbers;
import streams.Streams;
import java.util.Arrays;
import java.util.Queue;
import java.util.LinkedList;

public class Application {
    private static final Numbers numbers = Numbers.getInstance();
    private static final Streams streams = Streams.getInstance();

    public static void main(String[] args) {
        Runner numbersRunner = Numbers.createRunner(numbers);
        Runner streamsRunner = Streams.createRunner(streams);

        Queue<String> commands = new LinkedList<>(Arrays.asList(args));
        if (commands.isEmpty()) {
            commands.addAll(List.of(
                "findAllSums", "numb_3", "sum=1000",
                "tenSortedEvenRandomNumbers"
            ));
        }

        System.out.println("Hello, se1-play");
        numbersRunner.run(commands.toArray(new String[0]));
        streamsRunner.run(commands.toArray(new String[0]));
    }
}