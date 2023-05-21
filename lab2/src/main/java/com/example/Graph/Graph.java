package com.example.Graph;

import java.io.File;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Graph {
    int V;
    int S;
    ArrayList<ArrayList<Edge>> adjList;

    public Graph(String filePath) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);

            V = sc.nextInt();
            int E = sc.nextInt();

            adjList = new ArrayList<>(V);
            for (int i = 0; i < V; i++)
                adjList.add(i, new ArrayList<Edge>());

            for (int i = 0; i < E; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                int w = sc.nextInt();
                adjList.get(u).add(new Edge(v, w));
            }

            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e);
        }
    }

    public int size() {
        return this.V;
    }

    public void dijkstra(int S, int[] costs, int[] parents) {

        PriorityQueue<Pair> pq = new PriorityQueue<Pair>();
        boolean[] visited = new boolean[costs.length];

        for (int i = 0; i < this.V; i++) {
            costs[i] = (int) 1e8;
            parents[i] = Integer.MAX_VALUE;
        }

        costs[S] = 0;
        pq.add(new Pair(0, S));

        while (pq.size() != 0) {
            
            int node = pq.peek().node;
            int dis = pq.peek().distance;
            pq.remove();

            if(visited[node])continue;
            
            for (int i = 0; i < adjList.get(node).size(); i++) {
                
                Edge child = adjList.get(node).get(i);
                int newWt = dis + child.w;
                if (newWt < costs[child.v]) {
                    costs[child.v] = newWt;
                    parents[child.v] = node;
                    pq.add(new Pair(costs[child.v],child.v));
                }
            }

            visited[node] = true;
        }
    }

    public boolean Bellman_ford(int S, int[] costs, int[] parents) {
        // Initialize costs and parents arrays
        for (int i = 0; i < this.V; i++) {
            costs[i] = Integer.MAX_VALUE;
            parents[i] = Integer.MAX_VALUE;
        }
        costs[S] = 0;
    
        for (int k = 0; k < V - 1; k++) {
            boolean flag = false;
    
            for (int u = 0; u < V; u++) {
                for (Edge edge : adjList.get(u)) {
                    int v = edge.v;
                    int wt = edge.w;
    
                    if (costs[u] != Integer.MAX_VALUE && costs[u] + wt < costs[v]) {
                        costs[v] = costs[u] + wt;
                        parents[v] = u;
                        flag = true;
                    }
                }
            }
    
            if (!flag)
                break;
        }
    
        // Check for negative cycles
        boolean hasNegativeCycle = false;
        for (int u = 0; u < V; u++) {
            for (Edge edge : adjList.get(u)) {
                int v = edge.v;
                int wt = edge.w;
    
                if (costs[u] != Integer.MAX_VALUE && costs[u] + wt < costs[v]) {
                    // Found a negative cycle
                    hasNegativeCycle = true;
    
                    int temp = v;
                    for (int i = 0; i < V; i++) {
                        temp = parents[temp];
                        if (temp == v) {
                            return false; // Negative cycle reaches the destination vertex
                        }
                    }
                }
            }
        }
    
        return !hasNegativeCycle;
    }

    public boolean floydWarshall(int[][] predecessors, int[][] costs) {
        
        int graph[][] = new int[V][V];

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                graph[i][j] = (int) 1e8;
            }
        }

        for(int i=0;i<adjList.size();i++){
            for(int j=0;j<adjList.get(i).size();j++){
                graph[i][adjList.get(i).get(j).v] = adjList.get(i).get(j).w;
            }
        }

        for (int u = 0; u < V; u++) {
            for (int v = 0; v < V; v++) {
                costs[u][v] = graph[u][v];
                if (graph[u][v] == 1e8)
                    predecessors[u][v] = -1;
                else
                    predecessors[u][v] = u;
            }
            costs[u][u] = 0;
        }

        // Run the Floyd-Warshall algorithm
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (costs[i][k] != 1e8 && costs[k][j] != 1e8 && costs[i][j] > costs[i][k] + costs[k][j]) {
                        costs[i][j] = costs[i][k] + costs[k][j];
                        predecessors[i][j] = predecessors[k][j];
                    }
                }
            }
        }

        // Check for negative cycles
        for (int i = 0; i < V; i++) {
            if (costs[i][i] < 0) {
                return false;
            }
        }

        return true;
    }

    public String floydPath(int[][] predecessors, int u, int v) {
        int node = v;
        String path = "";
        while (node != u) {
            path = " -> " + String.valueOf(node) + path;
            node = predecessors[u][node];
        }
        return String.valueOf(node) + path;
    }

    public String path(int[] predecessors, int u, int v) {
        int node = v;
        String path = "";
        while (node != u) {
            path = " -> " + String.valueOf(node) + path;
            node = predecessors[node];
        }
        return String.valueOf(node) + path;
    }
}
