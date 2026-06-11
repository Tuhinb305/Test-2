import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//Problem: Find the first element in a list of integers.
public class FindFirst {
    public static void main(String[] args) {


        List<Integer> numbers = Arrays.asList(1, 3, 4, 667, 4);
        Optional<Integer> findFirst = numbers.stream()
                .findFirst();
        System.out.println(findFirst.get());

    }
}