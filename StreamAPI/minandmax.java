package StreamAPI;
import java.util.*;
public class minandmax {
public static void main(String[] args) {
	List<Integer> number=Arrays.asList(50,30,2,1);
	int min=number.stream().min(Integer::compareTo).orElseThrow();
	System.out.println(min);
	int max=number.stream().max(Integer::compareTo).orElseThrow();
	System.out.println(max);
}
}
