package pack.Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GraphAdjList {
	
	public ArrayList<Integer> bfsOfGraph(int V, 
			ArrayList<ArrayList<Integer>> adj){
		
		ArrayList<Integer> bfs = new ArrayList<>();
		boolean[] vis = new boolean[V];
		Queue<Integer> que = new LinkedList<>();
		
		que.add(0);
		vis[0] = true;
		
		while(!que.isEmpty()) {
			Integer node = que.poll();
			bfs.add(node);
			
			
			for(var neighbor : adj.get(node)) {
				if(vis[neighbor] == false) {
					vis[neighbor] = true;
					que.add(neighbor);
				}
			}
		}
		return bfs;
	}
	
	public ArrayList<Integer> dfsOfGraph(int V,
			ArrayList<ArrayList<Integer>> adj) {
		ArrayList<Integer> dfs = new ArrayList<>();
		boolean[] vis = new boolean[V];
		vis[0] = true;
		dfs(0, vis, dfs, adj);
		
		return dfs;
	}

	private void dfs(int node, boolean[] vis, ArrayList<Integer> dfs, ArrayList<ArrayList<Integer>> adj) {
		vis[node] = true;
		dfs.add(node);
		
//		Traverse to its neighbor
		for(Integer neighbor : adj.get(node)) {
			if(! vis[neighbor])
				dfs(neighbor, vis, dfs, adj);
		}
		
	}
}















