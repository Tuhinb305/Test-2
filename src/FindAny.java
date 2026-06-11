//Problem: Return any element from a list of integers.

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindAny {
    public static void main(String[] args) {
        List<Integer>numbers= Arrays.asList(4,3,4,4,56,6);
      Optional <Integer> anyElemet=numbers.stream()
              .findAny();
        System.out.println(anyElemet);

    }
}
