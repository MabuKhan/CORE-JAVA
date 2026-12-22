package LambdaExpression;
import java.util.function.Consumer;
public class consumerexample {
public static void main(String[] args) {
	Consumer<Integer> s=num -> System.out.println("Student roll number:"+num);
	s.accept(593);
}
}
