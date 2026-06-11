//20. Summarizing Statistics

import java.util.Arrays;
import java.util.List;
import java.util.IntSummaryStatistics;

public class SummarizingStatistics {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 34, 4);

        IntSummaryStatistics stats = numbers.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();

        System.out.println(stats);
    }
}