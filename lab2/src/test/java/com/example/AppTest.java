package com.example;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import org.junit.*;
import com.example.Graph.Graph;

/**
 * Unit test for simple App.
 */
public class AppTest 
{
    final int Inf = (int)1e8;

    @Test(timeout = 3000)
    public void NegativeCycleDijkstra()
    {
        String fileName = "GraphTests/test0.txt";
        Graph g = new Graph(fileName);
        
        g.dijkstra(0,  new int[g.size()],new String[g.size()]);
    }

    @Test
    public void NegativeCycleBellman()
    {
        String fileName = "GraphTests/test0.txt";
        Graph g = new Graph(fileName);
        
        boolean NOnegativeCycle = g.Bellman_ford(0, new int[g.size()], new String[g.size()]);
        
        assertEquals(false,NOnegativeCycle);
    }

    @Test
    public void NegativeCycleFloyd()
    {
        String fileName = "GraphTests/test0.txt";
        Graph g = new Graph(fileName);

        boolean NOnegativeCycle = g.floydWarshall(new int[g.size()][g.size()],new int[g.size()][g.size()]);
        
        assertEquals(false,NOnegativeCycle);
    }

    @Test
    public void NegativeEdgeDijkstra1()
    {
        String fileName = "GraphTests/test1.txt";
        Graph g = new Graph(fileName);
        
        int[] costs = new int[g.size()];
        g.dijkstra(0,costs,new String[g.size()]);

        int[] expected = {0,2,7,3,9,5,2};
        assertArrayEquals(expected,costs);
    }

    @Test
    public void NegativeEdgeBellman1()
    {
        String fileName = "GraphTests/test1.txt";
        Graph g = new Graph(fileName);
        
        int[] costs = new int[g.size()];
        g.Bellman_ford(0,costs, new String[g.size()]);
        
        int[] expected = {0,2,7,3,9,5,2};
        assertArrayEquals(expected,costs);
    }

    @Test
    public void NegativeEdgeFloyd1()
    {
        String fileName = "GraphTests/test1.txt";
        Graph g = new Graph(fileName);

        int [][]costs = new int[g.size()][g.size()];
        g.floydWarshall(new int[g.size()][g.size()],costs);
        
        int [][]expected = {
            {0,2,7,3,9,5,2},
            {Inf,0,Inf,2,Inf,4,6},
            {-2,0,0,-4,2,-2,-5},
            {Inf,Inf,Inf,0,Inf,2,4},
            {-4,-2,3,-6,0,-4,-7},
            {Inf,Inf,Inf,3,Inf,0,2},
            {Inf,Inf,Inf,1,Inf,3,0}
        };

        assertArrayEquals(expected,costs);
    }

    @Test
    public void NegativeEdgeDijkstra2()
    {
        String fileName = "GraphTests/test3.txt";
        Graph g = new Graph(fileName);
        
        int[] costs = new int[g.size()];
        g.dijkstra(0,costs,new String[g.size()]);

        int[] expected = {0,1,5,8,4,4,0};
        assertArrayEquals(expected,costs);
    }

    @Test
    public void NegativeEdgeBellman2()
    {
        String fileName = "GraphTests/test3.txt";
        Graph g = new Graph(fileName);
        
        int[] costs = new int[g.size()];
        g.Bellman_ford(0,costs, new String[g.size()]);
        
        int[] expected = {0,1,5,8,4,4,0};
        assertArrayEquals(expected,costs);
    }

}
