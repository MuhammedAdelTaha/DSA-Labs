package com.example;

import java.util.*;
import java.util.regex.Pattern;

import com.example.Graph.Graph;

class App{
    public static final String RED = "\033[0;31m";
    public static final String GREEN = "\033[0;32m";
    public static final String RESET = "\033[0m";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println(GREEN + "Shortest path algorithms\n" + RESET);
        System.out.println("Enter the graph file name:");
        String filepath = scanner.nextLine();
        Graph graph = new Graph(filepath);
        System.out.println("\n");

        while (true) {
            int op = validateInput(scanner, "Select operation:\nFind shortest path -> 1\nCheck for a negative cycle -> 2\nExit -> 3", 1, 3);
            System.out.println("\n");

            if (op == 3)
                break;
            
            switch (op) {
                case 1: {
                    int algorithm = validateInput(scanner, "Choose the algorithm to run:\nDijkstra -> 1\nBellman-Ford -> 2\nFloyd-Warshall -> 3", 1, 3);
                    System.out.println("\n");

                    // Dijkstra or Bellman-Ford
                    if (algorithm == 1 || algorithm == 2) {
                        int src = validateInput(scanner, "Enter the source node:", 0, graph.size() - 1);
                        System.out.println("\n");

                        int[] costs = new int[graph.size()];
                        int[] parents = new int[graph.size()];
                        if (algorithm == 1)
                            graph.dijkstra(src, costs, parents);
                        else
                            graph.Bellman_ford(src, costs, parents);

                        int subop = 0;
                        while (subop != 3) {
                            subop = validateInput(scanner, "Enter query:\nFind length of path to node -> 1\nGet path to node -> 2\nExit -> 3", 1, 3);
                            System.out.println("\n");
                            
                            int index = 0;
                            if (subop != 3) {
                                index = validateInput(scanner, "Enter the node index:", 0, graph.size() - 1);
                                System.out.println("\n");
                            }
                            switch (subop) {
                                case 1: {
                                    System.out.println("Path from node " + src + " to node " + index + " = " + GREEN + costs[index] + RESET);
                                    System.out.println("\n");
                                    break;
                                }

                                case 2: {
                                    System.out.println("Path from node " + src + " to node " + index + " is:");
                                    System.out.print(GREEN + graph.path(parents, src, index) + RESET);
                                    System.out.println("\n");
                                    break;
                                }
                            }
                        }
                    }

                    // Floyd-Warshall
                    if (algorithm == 3) {
                        int[][] costs = new int[graph.size()][graph.size()];
                        int[][] predecessors = new int[graph.size()][graph.size()];
                        graph.floydWarshall(predecessors, costs);

                        int subop = 0;
                        while (subop != 3) {
                            subop = validateInput(scanner, "Enter query:\nFind length of path to node -> 1\nGet path to node -> 2\nExit -> 3", 1, 3);
                            System.out.println("\n");

                            switch (subop) {
                                case 1: {
                                    int src = validateInput(scanner, "Enter the source node", 0, graph.size() - 1);
                                    System.out.println("\n");

                                    int dst = validateInput(scanner, "Enter the destination node", 0, graph.size() - 1);
                                    System.out.println("\n");

                                    System.out.println("Path from node " + src + " to node " + dst + " = " + GREEN + costs[src][dst] + RESET);
                                    System.out.println("\n");
                                    break;
                                }

                                case 2: {
                                    int src = validateInput(scanner, "Enter the source node", 0, graph.size() - 1);
                                    System.out.println("\n");

                                    int dst = validateInput(scanner, "Enter the destination node", 0, graph.size() - 1);
                                    System.out.println("\n");

                                    System.out.println("Path from node " + src + " to node " + dst + " is:");
                                    System.out.println(GREEN + graph.floydPath(predecessors, src, dst) + RESET);
                                    System.out.println("\n");
                                    break;
                                }
                            }
                        }
                    }
                    break;
                }
    
                case 2: {
                    int algorithm = validateInput(scanner, "Choose the algorithm to run:\nBellman-Ford -> 1\nFloyd-Warshall -> 2", 1, 2);
                    System.out.println("\n");

                    switch (algorithm) {
                        case 1: {
                            int src = validateInput(scanner, "Enter the source node:", 0, graph.size() - 1);
                            System.out.println("\n");
                            
                            int[] costs = new int[graph.size()];
                            int[] parents = new int[graph.size()];

                            if (graph.Bellman_ford(src, costs, parents))
                                System.out.println(GREEN + "No negative cycles detected" + RESET);
                            else
                                System.out.println(RED + "Negative cycles detected" + RESET);

                            break;
                        }
            
                        case 2: {
                            int[][] costs = new int[graph.size()][graph.size()];
                            int[][] predecessors = new int[graph.size()][graph.size()];

                            if (graph.floydWarshall(costs, predecessors))
                                System.out.println(GREEN + "No negative cycles detected" + RESET);
                            else
                                System.out.println(RED + "Negative cycles detected" + RESET);
                            break;
                        }
                    }
                    break;
                }
            }
        }
        scanner.close();
    }

    private static boolean isNumeric(String strNum) {
        Pattern pattern = Pattern.compile("-?\\d+(\\.\\d+)?");
        if (strNum == null) {
            return false;
        }
        return pattern.matcher(strNum).matches();
    }

    private static int validateInput(Scanner scanner, String msg, int min, int max) {
        int integer;
        while (true) {
            System.out.println(msg);
            String opString = scanner.nextLine();
            if (isNumeric(opString)) {
                integer = Integer.parseInt(opString);

                if (integer >= min && integer <= max)
                    break;
                else
                    System.out.println(RED + "Invalid input!" + RESET);
            }
            else
                System.out.println(RED + "Invalid input!" + RESET);
            System.out.println("\n");
        }
        return integer;
    }
}
