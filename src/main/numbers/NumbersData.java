package numbers;

import java.util.HashMap;
import java.util.Map;

public class NumbersData {

    private final Map<String, int[]> data = new HashMap<>();

    public NumbersData() {

        // sum = 30, positive even: 2 + 4 + 6 = 12
        data.put("numb", new int[] {1, 2, 3, 4, 5, 6, 9});

        // sum = 50, positive even: 10 + 20 + 8 = 38 ✅
        data.put("numb_1", new int[] {10, 20, 8, 7, 5});

        // sum = 1234 + 2838 + 2420 = 6492 ✅
        data.put("numb_2", new int[] {1234, 2838, 2420, 1, 3, 5});

        // sum of even positives = 80012 ✅
        data.put("numb_3", new int[] {50000, 30012, 999, 1});
    }

    public int[] getArr(String key) {
        return data.getOrDefault(key, new int[0]);
    }
}
