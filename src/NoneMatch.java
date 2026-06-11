//Problem: Check if there are no negative numbers in a list.

import java.util.Arrays;
import java.util.List;

public class NoneMatch {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,2,34,5,5);
        Boolean noneMatch=numbers.stream()
                .noneMatch(n->n>0);
        System.out.println(noneMatch);
    }
}
