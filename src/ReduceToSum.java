//Problem: Reduce a list of integers to their sum.

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class ReduceToSum {

    public static void main(String[] args) {
        List<Integer> numbers=Arrays.asList(2,3,4,5,5);
        int num=numbers.stream()
                .reduce( 0,Integer::sum);;
        System.out.println(num);

    }
}
