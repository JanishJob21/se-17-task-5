package tuesday;
import java.util.*;
import java.util.stream.Collectors;

public class NameLengthMap {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("lisa","Rose`","jennie","jisoo");

        Map<String, Integer> nameMap = names.stream()
                .collect(Collectors.toMap(
                        name -> name,          // key = name
                        name -> name.length()  // value = length of name
                ));

        System.out.println(nameMap);
    }
}