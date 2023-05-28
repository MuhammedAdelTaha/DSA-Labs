package com.example;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class GraphGenerator {
    private int numVertices;
    private int[][] adjacencyMatrix;
    private float density;

    public GraphGenerator(int numVertices, float density) {
        this.numVertices = numVertices;
        this.density = density;
        adjacencyMatrix = new int[numVertices][numVertices];

        int minWeight = 1;
        int maxWeight = 100;
        String filename = "GraphTests/graph.txt";

        if (density != 0)
            density -= 0.001f;

        do {
            density += 0.001f;
            long numEdges = (long)(numVertices * (numVertices - 1) * density);
            generateRandomGraph((int)numEdges, minWeight, maxWeight);
            write(filename, (int)numEdges);
        } while (!connected());
    }

    public GraphGenerator(int numVertices, float density,String filename) {
        this.numVertices = numVertices;
        this.density = density;
        adjacencyMatrix = new int[numVertices][numVertices];

        int minWeight = 1;
        int maxWeight = 100;

        File f = new File(filename);

        if(!f.exists()){
            if (density != 0)
                density -= 0.001f;

            do {
                density += 0.001f;
                long numEdges = (long)(numVertices * (numVertices - 1) * density);
                generateRandomGraph((int)numEdges, minWeight, maxWeight);
                write(filename, (int)numEdges);
            } while (!connected());
        }
    }

    public void generateRandomGraph(int numEdges, int minWeight, int maxWeight) {
        Random random = new Random();

        int edgesAdded = 0;
        while (edgesAdded < numEdges) {
            int src = random.nextInt(numVertices);
            int dst = random.nextInt(numVertices);
            int weight = random.nextInt(maxWeight - minWeight + 1) + minWeight;

            if (src != dst && adjacencyMatrix[src][dst] == 0) {
                adjacencyMatrix[src][dst] = weight;
                edgesAdded++;
            }
        }
    }

    public void write(String filename, int numEdges) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(numVertices + " " + numEdges + "\n");
            for (int i = 0; i < numVertices; i++) {
                for (int j = 0; j < numVertices; j++) {
                    if (adjacencyMatrix[i][j] != 0) {
                        writer.write(i + " " + j + " " + adjacencyMatrix[i][j] + "\n");
                    }
                }
            }
            writer.flush();
        } catch (IOException e) {
            System.err.println("Error writing graph to file: " + e.getMessage());
        }

        int x  = 1;
    }

    public int dfs(int[][] g, int index, boolean[] visited, int size) {

        if (visited[index])
            return 0;
        
        visited[index] = true;

        for (int i = 0; i < g.length; i++)
            if (!visited[i] && g[index][i] != 0)
                size = dfs(g, i, visited, size);

        return ++size;
    }

    boolean connected() {
        boolean[] visited = new boolean[adjacencyMatrix.length];
        int size = dfs(adjacencyMatrix, 0, visited, 0);
        return size == numVertices;
    }

    public static void main(String[] args) {

        int numVertices = 100;
        float density = 0.001f - 0.001f;
        int minWeight = 1;
        int maxWeight = 100;
        String filename = "lab2/GraphTests/graph.txt";

        GraphGenerator graph;
        do {
            density += 0.001f;
            long numEdges = (long)(numVertices * (numVertices - 1) * density);
            graph = new GraphGenerator(numVertices, density);
            graph.generateRandomGraph((int)numEdges, minWeight, maxWeight);
            graph.write(filename, (int)numEdges);
            
            System.out.println(graph.connected());
            System.out.println(numEdges);
            System.out.println(density);
            
            System.out.println("Graph data written to " + filename);

        } while (!graph.connected());
    }
}
