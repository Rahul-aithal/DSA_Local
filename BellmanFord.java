
import java.util.Scanner;

public class BellmanFord {
	private int distances[];
	private int n;
	public static final int MAX_VALUE = 999;

	public BellmanFord(int n) {
		this.n = n;
		distances = new int[n + 1];
	}

	public void BellmanFordEvaluation(int source, int adj_matrix[][]) {
		for (int node = 1; node <= n; node++) {
			distances[node] = MAX_VALUE;
		}
		distances[source] = 0;
		for (int node = 1; node <= n - 1; node++) {
			for (int src_node = 1; src_node <= n; src_node++) {
				for (int dest_node = 1; dest_node <= n; dest_node++) {
					if (adj_matrix[src_node][dest_node] != MAX_VALUE) {
						if (distances[dest_node] > distances[src_node]
								+ adj_matrix[src_node][dest_node])
							distances[dest_node] = distances[src_node]
									+ adj_matrix[src_node][dest_node];
					}
				}
			}
		}
		for (int vertex = 1; vertex <= n; vertex++) {
			System.out.println("distance of source " + source + " to " + vertex + " is " + distances[vertex]);
		}
	}

	public static void main(String[] args) {
		int n = 0;
		int source;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number of vertices");
		n = scanner.nextInt();
		int adj_matrix[][] = new int[n + 1][n + 1];
		System.out.println("Enter the adjacency matrix");
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				adj_matrix[i][j] = scanner.nextInt();
				if (i == j) {
					adj_matrix[i][j] = 0;
					continue;
				}
				if (adj_matrix[i][j] == 0) {
					adj_matrix[i][j] = MAX_VALUE;
				}
			}
		}
		System.out.println("Enter the source vertex");
		source = scanner.nextInt();
		BellmanFord bellmanford = new BellmanFord(n);
		bellmanford.BellmanFordEvaluation(source, adj_matrix);
		scanner.close();
	}
}
