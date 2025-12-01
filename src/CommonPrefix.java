import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class CommonPrefix {
    public static String longestCommonPrefix(String[] words) {
          String findSamllestWordLength= Arrays.stream(words).min(Comparator.comparing(s -> s.length())).orElse("Array is Empty");
          String longestPrefix = IntStream.rangeClosed(1, findSamllestWordLength.length())
                  .mapToObj(i -> findSamllestWordLength.substring(0, i))
                  .filter(prefix -> Arrays.stream(words).allMatch(s -> s.startsWith(prefix)))
                  .reduce((first, second) -> second)
                  .orElse("");
          return longestPrefix;
    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"flower", "flow", "flight"}));
        System.out.println(longestCommonPrefix(new String[]{"dog", "racecar", "car"}));
    }

}
