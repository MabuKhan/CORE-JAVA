package LambdaExpression;
interface Calculator1{
	int multiply(int a,int b);
}
public class Lambdawithoutflowerbrackets {
public static void main(String[] args) {
	Calculator1 c=(a,b)->a*b;
	System.out.println(c.multiply(2,5));
}
}
