package StreamAPI;

import java.util.stream.*;

public class streamGenerate {
	public static void main(String[] args) {
		Stream.generate(() -> "Java").limit(5).forEach(System.out::println);
	}
}
