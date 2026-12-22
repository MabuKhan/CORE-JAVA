package StreamAPI;
import java.util.*;
public class sortedandsortedcomparator {
public static void main(String[] args) {
	List<Integer> number=Arrays.asList(93,5,2,6,2,4,7,1);
	number.stream().sorted().forEach(System.out::println);
	System.out.println("\n");
	number.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
}
}
