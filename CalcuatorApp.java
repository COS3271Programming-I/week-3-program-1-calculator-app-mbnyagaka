import java.util.Scanner;

public class CalculatorApp {

	public static void main(String[] args) {
        Scanner userinput = new Scanner(System.in);

        System.out.print("Enter x (a positive decimal > 1): ");
        double x = userinput.nextDouble();

        System.out.print("Enter y (a positive decimal > 1): ");
        double y = userinput.nextDouble();

        double sum = x + y;
        double product = x * y;
        double quotient = x / y;
        double power = Math.pow(x, y);
        double logBaseYofX = Math.log(x) / Math.log(y); // log_y(x)

        System.out.println("\nResults:");
        System.out.println("x + y = " + sum);
        System.out.println("x * y = " + product);
        System.out.println("x / y = " + quotient);
        System.out.println("x ^ y = " + power);
        System.out.println("log base y of x (log_y(x)) = " + logBaseYofX);

        userinput.close();

	}

}
