//10. List First Names

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FirstName {
    public static void main(String[] args) {
        List<String> names= Arrays.asList("tuhin","boxi","nayna");
        Optional<String> firstName=names.stream()
                .findFirst();
        System.out.println(firstName.get());
    }
}
