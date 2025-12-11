import java.util.*;

public class Ques_25 {
    static void dfsUtil(int u, ArrayList<ArrayList<Integer>> adj, boolean[] vis) {
        vis[u] = true;
        System.out.print(u + " ");
        for (int v : adj.get(u)) if (!vis[v]) dfsUtil(v, adj, vis);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices and edges: ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        System.out.println("Enter edges (u v) 0-based:");
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u); // undirected
        }
        System.out.print("Enter start vertex: ");
        int start = sc.nextInt();
        boolean[] vis = new boolean[n];
        System.out.print("DFS: ");
        dfsUtil(start, adj, vis);
        System.out.println();
        sc.close();
    }
}
