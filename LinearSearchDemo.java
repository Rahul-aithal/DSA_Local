import java.util.Scanner;

public class LinearSearchDemo {

	public static void main(String[] args) {
		int n, key;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array");
		n = sc.nextInt();
		int a[] = new int[n];
		System.out.println("Enter " + n + " elements");
		for (int i = 0; i < n; i++)
			a[i] = sc.nextInt();
		System.out.println("Enter the key to search");
		key = sc.nextInt();
		linSearch(a, n, key);

		sc.close();
	}

	public static void linSearch(int a[], int n, int key) {
		int i;
		for (i = 0; i < n; i++) {
			if (key == a[i]) {
				System.out.println("Key element found in position " + i);
				break;
			}
		}
		if (i == n)
			System.out.println("Element is not found");
	}

}
