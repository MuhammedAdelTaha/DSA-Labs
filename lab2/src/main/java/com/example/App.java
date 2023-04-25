package com.example;

import java.util.*;
import com.example.Graph.Graph;

class App{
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
