package LambdaExpression;
import java.util.function.Predicate;
public class PredicateExamplepassorfail {
public static void main(String[] args) {
	Predicate<Integer> result= marks -> marks >= 35;
	System.out.println(result.test(30));
	System.out.println(result.test(30));
}
}
