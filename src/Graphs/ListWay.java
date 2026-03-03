package pack.Graphs;

import java.util.ArrayList;
@SuppressWarnings("unused")
public class ListWay {

	public static void main(String[] args) {
		int n = 3, m = 3;
		ArrayList<ArrayList<Integer>> adj = new ArrayList<ArrayList<Integer>>();
		
//		n + 1
		for(int idx = 0; idx <= n; idx++)
			adj.add(new ArrayList<Integer>());
		
//		edge 1---2
		adj.get(1).add(2);
		adj.get(2).add(1);
		
//		edge 2---3
		adj.get(2).add(3);
		adj.get(3).add(2);
		
//		edge 1---2
		adj.get(1).add(3);
		adj.get(3).add(1);
		
//		print all the edges
		for(int idx = 0; idx < n; idx++) {
			for(int jdx = 0; jdx < adj.get(idx).size(); jdx++) {
				System.out.print(adj.get(idx).get(jdx) + "");
			}
			System.out.println();
		} 
	}
}
