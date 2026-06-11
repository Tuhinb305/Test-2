//Problem: Find the maximum value in a list of integers.


import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindMaximum {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,3,56,7);
        Optional<Integer> max= numbers.stream()
                .max(Integer::compare);
        System.out.println(max);
    }

}
