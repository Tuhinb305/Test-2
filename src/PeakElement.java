//16. Peek Elements


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PeakElement {

    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,2,34,56,7,8);
        List<Integer> peakElements=numbers.stream()
                .peek(System.out::println)
                .collect(Collectors.toList());
        System.out.println(peakElements);
    }
}
