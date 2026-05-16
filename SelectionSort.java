
import java.util.*;
import java.io.*;

public class SelectionSort {

	public static void main(String a[]) throws IOException {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the number of elements to sort: ( >5000):");
		int n;
		n = scanner.nextInt();
		int[] inputArr = new int[n];
		PrintWriter out = new PrintWriter(new File("./dist/selection_RandomNos.txt"));
		Random rand = new Random();
		for (int i = 0; i < n; i++) {
			inputArr[i] = rand.nextInt(n);
			out.print(inputArr[i]);
			out.print(" ");
		}
		out.close();
		long startTime = System.nanoTime();
		selectSort(inputArr, n);
		long estimatedTime = System.nanoTime() - startTime;
		PrintWriter outA = new PrintWriter(new File("./dist/selection_SortedNos.txt"));

		for (int i = 0; i < n; i++) {
			outA.print(inputArr[i]);
			outA.print(" ");
		}
		outA.close();

		System.out.println("The time for sorting is " + (estimatedTime / 1000000000.0) + " secs");
		scanner.close();
	}

	static void selectSort(int a[], int n) {
		int i, j, min;
		for (i = 0; i < n - 2; i++) {
			min = i;
			for (j = i + 1; j < n - 1; j++) {
				if (a[j] < a[min])
					min = j;
			}
			swap(a, i, min);
		}
	}

	static void swap(int a[], int i, int j) {
		int temp;
		temp = a[i];
		a[i] = a[j];
		a[j] = temp;
	}
}
