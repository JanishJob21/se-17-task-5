package tuesday;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TopThreeNumbers {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5,9,1,7,3,8,2);

        List<Integer> top3 = numbers.stream()
                .sorted((a, b) -> b - a)   
                .limit(3)                  
                .collect(Collectors.toList());

        System.out.println("Top 3 largest numbers: " + top3);
    }
}
