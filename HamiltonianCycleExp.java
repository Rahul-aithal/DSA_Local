
import java.util.*;

class HamiltonianCycle {	
	private int adj[][], x[], n;
	boolean flag;

	public HamiltonianCycle() {
		Scanner src = new Scanner(System.in);
		System.out.println("Enter the number of nodes");
		flag = true;
		n = src.nextInt();
		x = new int[n + 1];
		x[1] = 1;
		for (int i = 2; i <= n; i++)
			x[i] = 0;
		adj = new int[n + 1][n + 1];
		System.out.println("Enter the adjacency matrix");
		for (int i = 1; i <= n; i++)
			for (int j = 1; j <= n; j++)
				adj[i][j] = src.nextInt();
		src.close();
	}

	public void nextValue(int k) {
		int j = 1;
		while (true) {
			x[k] = (x[k] + 1) % (n + 1);
			if (x[k] == 0)
				return;
			if (adj[x[k - 1]][x[k]] == 1)
				for (j = 1; j < k; j++)
					if (x[j] == x[k])
						break;
			if (j == k)
				if ((k < n) || ((k == n) && adj[x[n]][x[1]] == 1))
					return;
		}
	}

	public void getHCycle(int k) {
		while (true) {
			nextValue(k);
			if (x[k] == 0) {
				return;
			}
			if (k == n) {
				System.out.println("\nSolution : ");
				for (int i = 1; i <= n; i++)
					System.out.print(x[i] + " ");
				System.out.println(1);
			} else
				getHCycle(k + 1);
		}
	}
}

public class HamiltonianCycleExp {
	public static void main(String args[]) {
		HamiltonianCycle obj = new HamiltonianCycle();
		obj.getHCycle(2);
	}
}