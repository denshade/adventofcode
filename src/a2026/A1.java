package a2026;

import java.util.*;
import java.util.stream.Collectors;

public class A1 {


    public static Long getMaxCount(List<Long> numbers) {
        var maxValue = -1L;
        var maxCount = -1;
        for (int i = 1; i < numbers.size(); i++) {
            var counter = 1;
            while(i < numbers.size() && numbers.get(i - 1).equals(numbers.get(i))) {
                i++;
                counter++;
            }
            if (counter > maxCount) {
                maxCount = counter;
                maxValue = numbers.get(i - 1);
            }
        }
        return maxValue;
    }

    public static Long getMinCount(List<Long> numbers) {
        var minValue = Long.MAX_VALUE;
        var maxCount = Long.MAX_VALUE;
        for (int i = 1; i < numbers.size(); i++) {
            var counter = 1;
            while(i < numbers.size() && numbers.get(i - 1).equals(numbers.get(i))) {
                i++;
                counter++;
            }
            if (counter < maxCount) {
                maxCount = counter;
                minValue = numbers.get(i - 1);
            }
        }
        return minValue;
    }

    public static Long getMax(List<Long> numbers) {
        var lst = new ArrayList<Long>(numbers);
        Collections.sort(lst);
        var v1 = getMaxCount(lst);
        lst.remove(v1);
        var v2 = getMaxCount(lst);
        lst.remove(v2);
        var v3 = getMaxCount(lst);
        lst.remove(v3);
        return v1 * v2 * v3;
    }

    public static Long getMin(List<Long> numbers) {
        var lst = new ArrayList<>(numbers);
        Collections.sort(lst);
        var v1 = getMinCount(lst);
        lst.remove(v1);
        var v2 = getMinCount(lst);
        lst.remove(v2);
        var v3 = getMinCount(lst);
        lst.remove(v3);
        return v1 * v2 * v3;
    }
}
