import java.util.Scanner;

public class FactorialDemo {

	public static void main(String[] args) {
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n:");
		n = sc.nextInt();
		System.out.println("Factorial of n is " + fact(n));
		sc.close();
	}

	public static int fact(int n) {
		if (n == 0)
			return 1;
		else
			return n * fact(n - 1);
	}

}
