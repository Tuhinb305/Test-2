//Problem: Check if all numbers in a list are positive.


import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class AllMatch {
    public static void main(String[] args) {


        List<Integer> numbers = Arrays.asList(3, 9, -23);
        
        boolean positiveNumbers = numbers.stream()
                .allMatch(n -> n > 0);

        System.out.println(positiveNumbers);
    }
}