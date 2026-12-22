package LambdaExpression;

public class LambdaExpression {
public static void main(String[] args) {
	Runnable r=()->{
		System.out.println("hello java 8");
	};
	r.run();
}
}
