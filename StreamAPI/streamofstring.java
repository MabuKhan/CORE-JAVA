package StreamAPI;
import java.util.stream.*;
public class streamofstring {
public static void main(String[] args) {
	Stream<String> s=Stream.of("java","react","flutter");
	s.forEach(System.out::println);
}
}
