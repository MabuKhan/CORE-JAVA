package StreamAPI;
import java.util.stream.*;
public class streamIterate {
public static void main(String[] args) {
	Stream.iterate(1,n->n+1).limit(50).forEach(System.out::println);
}
}
