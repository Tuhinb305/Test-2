import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortList {

    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 56);

        List<Integer> sorted = nums.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(sorted);
    }
}