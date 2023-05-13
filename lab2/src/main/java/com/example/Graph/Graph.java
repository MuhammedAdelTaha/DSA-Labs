package com.example.Graph;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Graph {
    int V;
    int S;
    int[][] graph;
    // ArrayList<ArrayList<Edge>> adj;
    // ArrayList<int[]> edges;

    public Graph(String filePath) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);

            V = sc.nextInt();
            int E = sc.nextInt();

            // adj = new ArrayList<ArrayList<Edge>>(V);
            // for (int i = 0; i < V; i++) {
            // adj.add(new ArrayList<Edge>());
            // }

            graph = new int[V][V];
            // edges = new ArrayList<>(E);

            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    graph[i][j] = (int) 1e8;
                }
            }

            for (int i = 0; i < E; i++) {
                // int[] row = new int[3];
                int u = sc.nextInt();
                int v = sc.nextInt();
                int w = sc.nextInt();
                graph[u][v] = w;
                // row[0] = u;
                // row[1] = v;
                // row[2] = w;
                // edges.add(row);
                // adj.get(u).add(new Edge(v, w));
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
        // int cnt = this.V;
        // int[] complete= new int[V];

        for (int i = 0; i < this.V; i++) {
            costs[i] = (int) 1e8;
            parents[i] = "";
            // complete[i]=1;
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

                if (dis + edges[i] < costs[i]) {
                    costs[i] = dis + edges[i];
                    parents[i] = parents[node] + " " + node;
                    pq.add(new Pair(costs[i], i));
                }
            }

            // if(complete[node] == 0)continue;
            // ArrayList<Edge> edges = adj.get(node);
            // for (int i = 0; i < edges.size(); i++) {
            //     Edge e = edges.get(i);
            //     int adjNode = e.v;
            //     int edgeWeight = e.w;

            //     // if(complete[adjNode]==0)continue;
            //     if (dis + edgeWeight < costs[adjNode]) {
            //         costs[adjNode] = dis + edgeWeight;
            //         parents[adjNode] = parents[node] + " " + node;
            //         pq.add(new Pair(costs[adjNode], adjNode));
            //     }
            // }
            // complete[node]=0;
            // System.out.print("NODE : "+ node);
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

            // for (int[] it : this.edges) {
            // int u = it[0];
            // int v = it[1];
            // int wt = it[2];
            // if (costs[u] != 1e8 && costs[u] + wt < costs[v]) {
            // costs[v] = costs[u] + wt;
            // parents[v] = String.valueOf(u);
            // flag = true;
            // }
            // }
            /////////////////// TEST////////////////////
            // System.out.print("iteration " + k + " : ");
            // for (int k = 0; k < V; k++) {
            // if (k != 0) {
            // System.out.print(" ,");
            // }
            // System.out.print(costs[k]);
            // }
            // System.out.println();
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
        // for (int[] it : edges) {
        // int u = it[0];
        // int v = it[1];
        // int wt = it[2];
        // if (costs[u] != 1e8 && costs[u] + wt < costs[v]) {
        // flag = false;
        // }
        // }
        return flag;
    }

    public boolean floydWarshall(String[][] predecessors, int[][] costs) {
        for (int u = 0; u < V; u++) {
            for (int v = 0; v < V; v++) {
                costs[u][v] = graph[u][v];
                predecessors[u][v] = "";
            }
            costs[u][u] = 0;
        }

        // matrix before start
        // for (int i = 0; i < V; i++) {
        // for (int j = 0; j < V; j++) {
        // System.out.print(costs[i][j] + " ");
        // }
        // System.out.println();
        // }
        // System.out.println("\n");
        // Run the Floyd-Warshall algorithm
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (costs[i][k] != 1e8 && costs[k][j] != 1e8 && costs[i][j] > costs[i][k] + costs[k][j]) {
                        costs[i][j] = costs[i][k] + costs[k][j];
                        predecessors[i][j] = String.valueOf(k);
                    }
                }
            }
            /*
             * for(int i=0;i<V;i++){
             * for(int j=0;j<V;j++){
             * System.out.print(costs[i][j]+" ");
             * }
             * System.out.println();
             * }
             * System.out.println("\n");
             */
        }

        // Check for negative cycles
        for (int i = 0; i < V; i++) {
            if (costs[i][i] < 0) {
                return false;
            }
        }

        return true;
    }

    public int num_vertices() {
        return V;
    }

    // public void printGraph() {
    //     for (int i = 0; i < V; i++) {
    //         System.out.print(i + " -> ");
    //         for (Edge e : adj.get(i)) {
    //             System.out.print(e.v + "(" + e.w + ") ");
    //         }
    //         System.out.println();
    //     }
    // }
}
