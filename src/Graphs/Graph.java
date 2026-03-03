package pack.Graphs;

import java.util.ArrayList;

public class Graph {

	private int V;
	private ArrayList<ArrayList<Integer>> adjList;
	
	public Graph(int v) {
		this.V = v;
		adjList = new ArrayList<ArrayList<Integer>>();
		
		for(int idx = 0; idx < v; idx++) {
			adjList.add(new ArrayList<Integer>());
		}
	}
	
//	u -> the edge which the new wants to make path, v -> new edge               
	public void addEdge(int u, int v) {
		adjList.get(u).add(v);
		adjList.get(v).add(u);
	}
	
//	Displaying the graph
	public void display() {
		for(int idx = 0; idx < V; idx++) {
			System.out.print(idx + " -> ");
			for(Integer data : adjList.get(idx)) {
				System.out.print(data + " -> ");
			}
			System.out.println();
		}
	}
}

/* Using Map
 package pack.Graphs;

import java.util.*;

public class Graph<T> {
    private Map<T, ArrayList<T>> adjList;

    // Constructor
    public Graph() {
        adjList = new HashMap<>();
    }

    // Add a new node to the graph
    public void addNode(T node) {
        adjList.putIfAbsent(node, new ArrayList<>());
    }

    // Generic addEdge method
    public void addEdge(T u, T v) {
        adjList.putIfAbsent(u, new ArrayList<>()); // Ensure node exists
        adjList.putIfAbsent(v, new ArrayList<>());
        adjList.get(u).add(v);
        adjList.get(v).add(u); // Undirected graph
    }

    // Displaying the graph
    public void display() {
        for (T node : adjList.keySet()) {
            System.out.print(node + " -> ");
            for (T neighbor : adjList.get(node)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Graph<String> g = new Graph<>();

        g.addNode("A");
        g.addNode("B");
        g.addNode("C");
        g.addNode("D");

        g.addEdge("A", "B");
        g.addEdge("A", "C");
        g.addEdge("B", "D");
        g.addEdge("C", "D");

        g.display();
    }
}

 */
