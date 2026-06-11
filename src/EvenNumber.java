import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

///Problem: Given a list of integers, return a list containing only even numbers.


public class EvenNumber {

    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(2,3,4,5);
        List<Integer> evenNumbers= num.stream()
                .filter(n ->n %2==0)
                .collect(Collectors.toList());
        System.out.println(evenNumbers);

    }
}
