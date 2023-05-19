package com.example.Graph;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Graph {
    int V;
    int S;
    int[][] graph;

    public Graph(String filePath) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);

            V = sc.nextInt();
            int E = sc.nextInt();

            graph = new int[V][V];

            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    graph[i][j] = (int) 1e8;
                }
            }

            for (int i = 0; i < E; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                int w = sc.nextInt();
                graph[u][v] = w;
            }

            sc.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public int size() {
        return this.V;
    }

    public void dijkstra(int S, int[] costs, String[] parents) {
        PriorityQueue<Pair> pq = new PriorityQueue<Pair>();
        boolean[] visited = new boolean[costs.length];

        for (int i = 0; i < this.V; i++) {
            costs[i] = (int) 1e8;
            parents[i] = "";
        }

        costs[S] = 0;
        pq.add(new Pair(0, S));

        while (pq.size() != 0) {
            int dis = pq.peek().distance;
            int node = pq.peek().node;
            pq.remove();
            
            int[] edges = graph[node];
            for (int i = 0; i < edges.length; i++) {
                if (edges[i] == 1e8)
                    continue;
                    
                if (dis + edges[i] < costs[i] && !visited[i]) {
                    costs[i] = dis + edges[i];
                    parents[i] = parents[node] + " " + node;
                    pq.add(new Pair(costs[i], i));
                }
            }
            
            visited[node] = true;
        }
    }

    public boolean Bellman_ford(int S, int[] costs, String[] parents) {
        for (int i = 0; i < this.V; i++) {
            costs[i] = (int) 1e8;
            parents[i] = "";
        }
        costs[S] = 0;

        for (int k = 0; k < V - 1; k++) {
            boolean flag = false;

            for (int u = 0; u < V; u++) {
                for (int v = 0; v < V; v++) {
                    int wt = graph[u][v];

                    if (wt != 1e8 && costs[u] != 1e8 && costs[u] + wt < costs[v]) {
                        costs[v] = costs[u] + wt;
                        parents[v] = String.valueOf(u);
                        flag = true;
                    }
                }
            }

            if (flag == false)
                break;
        }

        boolean flag = true;
        for (int u = 0; u < V; u++) {
            for (int v = 0; v < V; v++) {
                int wt = graph[u][v];
                if (wt != 1e8 && costs[u] != 1e8 && costs[u] + wt < costs[v]) {
                    flag = false;
                }
            }
        }
        return flag;
    }

    public boolean floydWarshall(int[][] predecessors, int[][] costs) {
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
        String reversedPath = "";
        while (node != u) {
            reversedPath = " -> " + String.valueOf(node) + reversedPath;
            node = predecessors[u][node];
        }
        return String.valueOf(node) + reversedPath;
    }

    public void printGraph() {
        for (int u = 0; u < V; u++) {
            System.out.print(u + " -> ");
            for (int v = 0; v < V; v++) {
                if (graph[u][v] == 1e8)
                    continue;

                System.out.print(v + "(" + graph[u][v] + ") ");
            }
            System.out.println();
        }
    }
}
