//19. Convert to Set

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ConvertToSet {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,2,3,45);
        Set<Integer>uniqueNumbers=numbers.stream()
                .collect(Collectors.toSet());
        System.out.println(uniqueNumbers);
    }
}
