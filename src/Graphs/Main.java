package pack.Graphs;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		 GraphAdjList g = new GraphAdjList();
	        int V = 6;  // Number of nodes

	        // Initialize adjacency list
	        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
	        for(int i = 0; i < V; i++) {
	            adj.add(new ArrayList<>());
	        }

	        // Add edges (Undirected Graph)
	        adj.get(0).add(1);
	        adj.get(0).add(5);
	        adj.get(1).add(0);
	        adj.get(1).add(2);
	        adj.get(1).add(4);
	        adj.get(2).add(1);
	        adj.get(2).add(5);
	        adj.get(3).add(1);
	        adj.get(4).add(1);
	        adj.get(5).add(0);
	        adj.get(5).add(2);

	        // Perform DFS
	        System.out.println("BFS Traversal: " + g.bfsOfGraph(V, adj));
	        ArrayList<Integer> result = g.dfsOfGraph(V, adj);
	        System.out.println("DFS Traversal: " + result);
	}
}
