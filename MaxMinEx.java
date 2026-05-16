import java.util.Scanner;

public class MaxMinEx {

	public static void main(String[] args) {
		int n;
		int mm[] = new int[2];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array size");
		n = sc.nextInt();
		int a[] = new int[n];
		System.out.println("Enter the array elements");
		for (int i = 0; i < n; i++)
			a[i] = sc.nextInt();
		MaxMin(a, 0, n - 1, mm);
		System.out.println("Max element=" + mm[0] + " Min element=" + mm[1]);
		sc.close();
	}

	public static void MaxMin(int a[], int i, int j, int mm[]) {
		int mid;
		int mm1[] = new int[2];
		if (i == j)
			mm[0] = mm[1] = a[i];
		else if (i == j - 1) {
			if (a[i] < a[j]) {
				mm[0] = a[j];
				mm[1] = a[i];
			} else {
				mm[0] = a[i];
				mm[1] = a[j];
			}
		} else {
			mid = (i + j) / 2;
			MaxMin(a, i, mid, mm);
			MaxMin(a, mid + 1, j, mm1);
			if (mm[0] < mm1[0])
				mm[0] = mm1[0];
			if (mm[1] > mm1[1])
				mm[1] = mm1[1];
		}
	}
}
