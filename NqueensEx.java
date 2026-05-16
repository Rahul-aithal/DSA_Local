
import java.util.Scanner;
import java.lang.Math;

public class NqueensEx {
	static int count = 0;
	static int a[];

	public static void main(String[] args) {
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of Queens\n");
		n = sc.nextInt();
		if (n == 2 || n == 3) {
			System.out.println("No solution");
			sc.close();
			return;
		}
		a = new int[n + 1];
		queen(1, n);
		System.out.println("\nTotal solutions=" + count);
		sc.close();
	}

	static boolean place(int k, int i) {
		int j;
		for (j = 1; j < k; j++) {
			if ((a[j] == i) || ((Math.abs(a[j] - i) == Math.abs(j - k))))
				return false;
		}
		return true;
	}

	static void queen(int k, int n) {				
		int i;
		for (i = 1; i <= n; ++i) {
			if (place(k, i)) {
				a[k] = i;
				if (k == n) {
					print_sol(n);
				} else {
					queen(k + 1, n);
				}
			}
		}
	}

	static void print_sol(int n) {
		int i, j;
		count++;
		System.out.println("\n\nSolution #" + count);
		for (i = 1; i <= n; i++) {
			for (j = 1; j <= n; j++) {
				if (a[i] == j)
					System.out.print("Q\t");
				else
					System.out.print("*\t");
			}
			System.out.print("\n");
		}
	}

}
