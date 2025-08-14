import java.util.Scanner;
public class Calculator{
	public static void main(String [] args){
		double number1;
		double number2;
		double sum;
		double sub;
		double product;
		double div;
		Scanner input = new Scanner(System.in);
		System.out.println("enter first number :");
		number1 = input.nextDouble();
		System.out.println("enter second nuber ");
		number2 = input.nextDouble();
		sum = number1 + number2;
		sub = number1 - number2;
		product = number1 * number2;
		div = number1 / number2;
		System.out.println("the sum of number is "+ sum);
		System.out.println("the diffrence is: " + sub);
		System.out.println("the product is : " + product);
		System.out.println("the quotient is :" + div);
		input.close();
	}
}