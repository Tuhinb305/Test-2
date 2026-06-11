//17. Limit Stream


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LimitStream {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,2,3,4,567,4);
        List<Integer> limit=numbers.stream()
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(limit);
    }
}
