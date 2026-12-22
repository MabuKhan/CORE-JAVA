package StreamAPI;
import java.util.*;
public class convertingtoUppercase {
public static void main(String[] args) {
	List<String> names=Arrays.asList("java","python");
	names.stream().map(String::toUpperCase)
	.forEach(System.out::println);
	
}
}
