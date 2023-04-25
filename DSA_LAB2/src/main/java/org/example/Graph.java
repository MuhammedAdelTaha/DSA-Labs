package org.example;

import java.io.*;
import java.util.*;

class Graph {
    int V;
    int S;
    int[][] costs;
    ArrayList<ArrayList<Edge>> adj;
    ArrayList<int[]> edges;

    Graph(String filePath) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);

            V = sc.nextInt();
            int E = sc.nextInt();

            adj = new ArrayList<ArrayList<Edge>>(V);
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<Edge>());
            }

            costs = new int[V][V];
            edges = new ArrayList<>(E);

            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    costs[i][j] = (int) 1e8;
                }
            }

            for (int i = 0; i < E; i++) {
                int[] row = new int[3];
                int u = sc.nextInt();
                int v = sc.nextInt();
                int w = sc.nextInt();
                costs[u][v] = w;
                row[0] = u;
                row[1] = v;
                row[2] = w;
                edges.add(row);
                adj.get(u).add(new Edge(v, w));
            }

            sc.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    int size() {
        return this.V;
    }

    void dijkstra(int S, int[] costs, String[] parents) {
        PriorityQueue<Pair> pq = new PriorityQueue<Pair>();
        int cnt = this.V;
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

            // if(complete[node] == 0)continue;
            ArrayList<Edge> edges = adj.get(node);
            for (int i = 0; i < edges.size(); i++) {
                Edge e = edges.get(i);
                int adjNode = e.v;
                int edgeWeight = e.w;

                // if(complete[adjNode]==0)continue;
                if (dis + edgeWeight < costs[adjNode]) {
                    costs[adjNode] = dis + edgeWeight;
                    parents[adjNode] = parents[node] + " " + node;
                    pq.add(new Pair(costs[adjNode], adjNode));
                }
            }
            // complete[node]=0;
            // System.out.print("NODE : "+ node);
        }
    }

    boolean Bellman_ford(int S, int[] costs, String[] parents) {
        for (int i = 0; i < this.V; i++) {
            costs[i] = (int) 1e8;
            parents[i] = "";
        }
        costs[S] = 0;

        for (int i = 0; i < V - 1; i++) {
            boolean flag = false;
            for (int[] it : this.edges) {
                int u = it[0];
                int v = it[1];
                int wt = it[2];
                if (costs[u] != 1e8 && costs[u] + wt < costs[v]) {
                    costs[v] = costs[u] + wt;
                    parents[v] = String.valueOf(u);
                    flag = true;
                }
            }
            /////////////////// TEST////////////////////
            System.out.print("iteration  " + i + " : ");
            for (int k = 0; k < V; k++) {
                if (k != 0) {
                    System.out.print(" ,");
                }
                System.out.print(costs[k]);
            }
            System.out.println();
            if (flag == false)
                break;
        }
        boolean flag = true;
        for (int[] it : edges) {
            int u = it[0];
            int v = it[1];
            int wt = it[2];
            if (costs[u] != 1e8 && costs[u] + wt < costs[v]) {
                flag = false;
            }
        }
        return flag;
    }

    boolean floydWarshall(String[][] predecessors) {
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                predecessors[i][j] = "";
            }
            costs[i][i] = 0;
        }

        // matrix before start
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                System.out.print(costs[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\n");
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

    int num_vertices() {
        return V;
    }

    void printGraph() {
        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (Edge e : adj.get(i)) {
                System.out.print(e.v + "(" + e.w + ") ");
            }
            System.out.println();
        }
    }

}

class Edge {
    int v, w;

    Edge(int v, int w) {
        this.v = v;
        this.w = w;
    }
}

class Pair implements Comparable<Pair> {
    int node;
    int distance;

    public Pair(int distance, int node) {
        this.node = node;
        this.distance = distance;
    }

    public int compareTo(Pair other) {
        return Integer.compare(this.distance, other.distance);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the file path:");
        String filePath = scanner.nextLine();

        Graph graph = new Graph(filePath);
        graph.printGraph();
        int v = graph.num_vertices();

        /*
         * example link :
         * https://www.geeksforgeeks.org/shortest-path-in-a-directed-graph-by-dijkstras-
         * algorithm/
         * 4 5
         * 0 1 1
         * 0 2 4
         * 1 2 2
         * 1 3 6
         * 2 3 3
         */
        int[] costs = new int[v];
        String[] parents = new String[v];
        int s;
        System.out.println("Enter source node :");
        s = scanner.nextInt();
        graph.dijkstra(s, costs, parents);

        System.out.print("Cost from source node \" " + s + " \"to destinations = ");
        for (int i = 0; i < v; i++) {
            System.out.print(costs[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < v; i++) {
            System.out.println("Parents of " + i + " is " + parents[i]);
        }
        System.out.println();
        /*
         * example link : https://www.javatpoint.com/bellman-ford-algorithm
         * 4 5
         * 0 2 5
         * 0 1 4
         * 2 1 7
         * 1 3 7
         * 3 2 -15
         * int[] costs=new int[v];
         * String[] parents=new String[v];
         * int s;
         * System.out.println("Enter source node :") ;
         * s=scanner.nextInt();
         * if(graph.Bellman_ford(s,costs,parents))
         * System.out.println("graph has no negative cycle");
         * else System.out.println("graph has negative cycle");
         * for(int i=0;i<v;i++){
         * System.out.println(i + ": "+costs[i]);
         * }
         * for(int i=0;i<v;i++){
         * System.out.println("Parent of "+ i + " is  "+parents[i]);
         * }
         * 
         */

        /*
         * example link :https://www.geeksforgeeks.org/floyd-warshall-algorithm-dp-16/
         * 4 4
         * 0 1 5
         * 0 3 10
         * 1 2 3
         * 2 3 1
         * String[][] predessor= new String[v][v];
         * if(graph.floydWarshall(predessor))
         * System.out.println("graph has no negative cycle");
         * else System.out.println("graph has negative cycle");
         * for(int i=0;i<v;i++){
         * for(int j=0;j<v;j++){
         * System.out.print(graph.costs[i][j]+" ");
         * }
         * System.out.println();
         * }
         * for(int i=0;i<v;i++){
         * for(int j=0;j<v;j++) {
         * if (predessor[i][j] == "") continue;
         * System.out.println("last parent edit path from ( " + i + "," + j + " ) is " +
         * predessor[i][j] + " ");
         * }
         * }
         * 
         */

    }
}