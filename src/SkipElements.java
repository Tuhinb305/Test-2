//18. Skip Elements


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SkipElements {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,3,4,567,8);
        List<Integer> skip=numbers.stream()
                .skip(2)
                .collect(Collectors.toList());
        System.out.println(skip);
    }
}
