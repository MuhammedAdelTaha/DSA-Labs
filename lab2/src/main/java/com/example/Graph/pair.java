package com.example.Graph;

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