package LambdaExpression;
import java.util.function.Consumer;
public class staticmethod {
static void display(String name) {
	System.out.println(name);
}
public static void main(String[] args) {
	Consumer<String> c=staticmethod::display;
	c.accept("patan");
}
}
