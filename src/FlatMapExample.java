import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapExample {
    public static void main(String[] args) {

        List<List<Integer>> nestedNumbers = Arrays.asList(
                Arrays.asList(1, 3, 5, 7, 9),
                Arrays.asList(2, 4, 6, 8)
        );

        List<Integer> flatList = nestedNumbers.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        System.out.println(flatList);
    }
}