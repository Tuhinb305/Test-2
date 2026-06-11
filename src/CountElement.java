import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountElement {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(12, 34, 56, 78, 1, 2, 4);

        long count = numbers.stream()
                .filter(n -> n > 5)
                .count();

        System.out.println(count);
    }
}