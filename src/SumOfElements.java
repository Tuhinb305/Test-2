//Problem: Calculate the sum of elements in a list of integers.

import java.util.Arrays;
import java.util.List;

public class SumOfElements {

    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(2,3,4,54,43);
        Integer sum=numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum);
    }
}
