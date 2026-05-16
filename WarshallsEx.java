
import java.util.Scanner;

public class WarshallsEx {

	public static void main(String[] args) 
	{
		int n,i,j;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no of vertices");
		n=sc.nextInt();
		int adj[][] = new int [n+1][n+1];
		System.out.println("Enter the adjacency matrix ");
		for(i=1;i<=n;i++)
			for(j=1;j<=n;j++)
			{
				adj[i][j]=sc.nextInt();
			}

		warshall(adj,n);
		System.out.println("The distance matrix of the shortest paths� lengths");
		for(i=1;i<=n;i++)
		{
			for(j=1;j<=n;j++)
			{
				System.out.print(adj[i][j]+"\t");
			}
			System.out.println();
		}

	}

	static void warshall(int adj[][],int n)
	{
		int i,j,k;
		for(k=1;k<=n;k++)
			for(i=1;i<=n;i++)
				for(j=1;j<=n;j++)
					adj[i][j]=adj[i][j] | (adj[i][k] & adj[k][j]);

	}
}

