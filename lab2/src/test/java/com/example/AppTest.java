package com.example;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.*;
import com.example.Graph.Graph;

public class AppTest 
{
    final int Inf = (int)1e8;

    /* negative Cycle Test */
    @Test
    public void NegativeCycleBellman()
    {
        String fileName = "GraphTests/test0.txt";
        Graph g = new Graph(fileName);
        
        boolean NOnegativeCycle = g.Bellman_ford(0, new int[g.size()], new int[g.size()]);
        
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

    /* Negative edge Test */
    @Test
    public void NegativeEdgeDijkstra1()
    {
        String fileName = "GraphTests/test1.txt";
        Graph g = new Graph(fileName);
        
        int[] costs = new int[g.size()];
        g.dijkstra(0,costs,new int[g.size()]);

        int[] expected = {0,2,7,3,9,5,2};
        assertFalse(costs.toString() == expected.toString());
    }

    @Test
    public void NegativeEdgeBellman1()
    {
        String fileName = "GraphTests/test1.txt";
        Graph g = new Graph(fileName);
        
        int[] costs = new int[g.size()];
        g.Bellman_ford(0,costs, new int[g.size()]);
        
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
        g.dijkstra(0,costs,new int[g.size()]);

        int[] expected =  {0,1,5,8,4,4,-1};
        assertFalse(costs.toString() == expected.toString());  
    }
  
    @Test
    public void NegativeEdgeBellman2()
    {
        String fileName = "GraphTests/test3.txt";
        Graph g = new Graph(fileName);
        
        int[] costs = new int[g.size()];
        g.Bellman_ford(0,costs, new int[g.size()]);
        
        int[] expected =  {0,1,5,8,4,4,-1};
        assertArrayEquals(expected,costs);
    }

    @Test
    public void NegativeEdgeFloyd2()
    {
        String fileName = "GraphTests/test3.txt";
        Graph g = new Graph(fileName);

        int [][]costs = new int[g.size()][g.size()];
        g.floydWarshall(new int[g.size()][g.size()],costs);
        
        int [][]expected = {
            {0,1,5,8,4,4,-1},
            {Inf,0,9,7,3,8,3},
            {Inf,Inf,0,Inf,0,-1,-6},
            {Inf,Inf,2,0,2,1,-4},
            {Inf,Inf,Inf,Inf,0,Inf,Inf},
            {Inf,Inf,Inf,Inf,1,0,Inf},
            {Inf,Inf,Inf,Inf,Inf,Inf,0}
        };       

        assertArrayEquals(expected,costs);
    }

    /*** Time Tests ***/
    @Test
    public void dijkstraVsBellman100()
    {
        String fileName = "GraphTests/graph100.txt";
        GraphGenerator generator = new GraphGenerator(100, 0, fileName);
        Graph g = new Graph(fileName);
        
        long DJstartTime = System.nanoTime();
        g.dijkstra(0,new int[g.size()],new int[g.size()]);
        long DJendTime   = System.nanoTime();

        long DJtotalTime = DJendTime - DJstartTime; 
        
        long BFstartTime = System.nanoTime();
        g.Bellman_ford(0,new int[g.size()], new int[g.size()]);
        long BFendTime   = System.nanoTime();

        long BFtotalTime = BFendTime - BFstartTime;

        assertTrue(DJtotalTime < BFtotalTime);
    }

    @Test
    public void dijkstraVsBellman100M()
    {
        String fileName = "GraphTests/graph100M.txt";
        GraphGenerator generator = new GraphGenerator(100, 0.5f, fileName);
        Graph g = new Graph(fileName);
        
        long DJstartTime = System.nanoTime();
        g.dijkstra(0,new int[g.size()],new int[g.size()]);
        long DJendTime   = System.nanoTime();

        long DJtotalTime = DJendTime - DJstartTime; 
        
        long BFstartTime = System.nanoTime();
        g.Bellman_ford(0,new int[g.size()], new int[g.size()]);
        long BFendTime   = System.nanoTime();

        long BFtotalTime = BFendTime - BFstartTime;

        assertTrue(DJtotalTime < BFtotalTime);
    }

    @Test
    public void dijkstraVsBellman100H()
    {
        String fileName = "GraphTests/graph100H.txt";
        GraphGenerator generator = new GraphGenerator(100, 1f, fileName);
        Graph g = new Graph(fileName);
        
        long DJstartTime = System.nanoTime();
        g.dijkstra(0,new int[g.size()],new int[g.size()]);
        long DJendTime   = System.nanoTime();

        long DJtotalTime = DJendTime - DJstartTime; 
        
        long BFstartTime = System.nanoTime();
        g.Bellman_ford(0,new int[g.size()], new int[g.size()]);
        long BFendTime   = System.nanoTime();

        long BFtotalTime = BFendTime - BFstartTime;

        assertTrue(DJtotalTime > BFtotalTime);
    }

    @Test
    public void dijkstraVsBellman1k()
    {
        String fileName = "GraphTests/graph1k.txt";
        GraphGenerator generator = new GraphGenerator(1000, 0, fileName);
        Graph g = new Graph(fileName);
        
        long DJstartTime = System.nanoTime();
        g.dijkstra(0,new int[g.size()],new int[g.size()]);
        long DJendTime   = System.nanoTime();

        long DJtotalTime = DJendTime - DJstartTime; 
        
        long BFstartTime = System.nanoTime();
        g.Bellman_ford(0,new int[g.size()], new int[g.size()]);
        long BFendTime   = System.nanoTime();

        long BFtotalTime = BFendTime - BFstartTime;

        assertTrue(DJtotalTime < BFtotalTime);
    }

    @Test
    public void dijkstraVsBellman1kM()
    {
        String fileName = "GraphTests/graph1kM.txt";
        GraphGenerator generator = new GraphGenerator(1000, 0.5f, fileName);
        Graph g = new Graph(fileName);
        
        long DJstartTime = System.nanoTime();
        g.dijkstra(0,new int[g.size()],new int[g.size()]);
        long DJendTime   = System.nanoTime();

        long DJtotalTime = DJendTime - DJstartTime; 
        
        long BFstartTime = System.nanoTime();
        g.Bellman_ford(0,new int[g.size()], new int[g.size()]);
        long BFendTime   = System.nanoTime();

        long BFtotalTime = BFendTime - BFstartTime;

        assertTrue(DJtotalTime < BFtotalTime);
    }

    @Test
    public void dijkstraVsBellman1kH()
    {
        String fileName = "GraphTests/graph1kH.txt";
        GraphGenerator generator = new GraphGenerator(1000, 1f, fileName);
        Graph g = new Graph(fileName);
        
        long DJstartTime = System.nanoTime();
        g.dijkstra(0,new int[g.size()],new int[g.size()]);
        long DJendTime   = System.nanoTime();

        long DJtotalTime = DJendTime - DJstartTime; 
        
        long BFstartTime = System.nanoTime();
        g.Bellman_ford(0,new int[g.size()], new int[g.size()]);
        long BFendTime   = System.nanoTime();

        long BFtotalTime = BFendTime - BFstartTime;

        assertTrue(DJtotalTime < BFtotalTime);
    }

    @Test
    public void dijkstraVsBellman10k()
    {
        String fileName = "GraphTests/graph10k.txt";
        GraphGenerator generator = new GraphGenerator(10000, 0, fileName);
        Graph g = new Graph(fileName);
        
        long DJstartTime = System.nanoTime();
        g.dijkstra(0,new int[g.size()],new int[g.size()]);
        long DJendTime   = System.nanoTime();

        long DJtotalTime = DJendTime - DJstartTime; 
        
        long BFstartTime = System.nanoTime();
        g.Bellman_ford(0,new int[g.size()], new int[g.size()]);
        long BFendTime   = System.nanoTime();

        long BFtotalTime = BFendTime - BFstartTime;

        assertTrue(DJtotalTime < BFtotalTime);
    }

    @Test
    public void dijkstraVsBellman10kM()
    {
        String fileName = "GraphTests/graph10kM.txt";
        GraphGenerator generator = new GraphGenerator(10000, 0.5f, fileName);
        Graph g = new Graph(fileName);
        
        long DJstartTime = System.nanoTime();
        g.dijkstra(0,new int[g.size()],new int[g.size()]);
        long DJendTime   = System.nanoTime();

        long DJtotalTime = DJendTime - DJstartTime; 
        
        long BFstartTime = System.nanoTime();
        g.Bellman_ford(0,new int[g.size()], new int[g.size()]);
        long BFendTime   = System.nanoTime();

        long BFtotalTime = BFendTime - BFstartTime;

        assertTrue(DJtotalTime < BFtotalTime);
    }

    @Test
    public void dijkstraVsBellman10kH()
    {
        String fileName = "GraphTests/graph10kH.txt";
        GraphGenerator generator = new GraphGenerator(10000, 1f, fileName);
        Graph g = new Graph(fileName);
        
        long DJstartTime = System.nanoTime();
        g.dijkstra(0,new int[g.size()],new int[g.size()]);
        long DJendTime   = System.nanoTime();

        long DJtotalTime = DJendTime - DJstartTime; 
        
        long BFstartTime = System.nanoTime();
        g.Bellman_ford(0,new int[g.size()], new int[g.size()]);
        long BFendTime   = System.nanoTime();

        long BFtotalTime = BFendTime - BFstartTime;

        assertTrue(DJtotalTime < BFtotalTime);
    }

    /****** Paths Tests ******/
    @Test
    public void DijkstraPath()
    {
        String fileName = "GraphTests/test4.txt";
        Graph g = new Graph(fileName);
        
        int[] costs = new int[g.size()];
        int[] path = new int[g.size()];
        g.dijkstra(0, costs, path);

        String[] paths = new String[g.size()];
        for (int i = 0; i < g.size(); i++)
            paths[i] = g.path(path, 0, i);

        String[] expected = {"0", "0 -> 1", "0 -> 2", "0 -> 2 -> 3", "0 -> 1 -> 4", "0 -> 1 -> 4 -> 5", "0 -> 1 -> 4 -> 6"};
        assertArrayEquals(expected, paths);
    }

    @Test
    public void BellmanPath()
    {
        String fileName = "GraphTests/test4.txt";
        Graph g = new Graph(fileName);
        
        int[] costs = new int[g.size()];
        int[] path = new int[g.size()];
        g.Bellman_ford(0, costs, path);

        String[] paths = new String[g.size()];
        for (int i = 0; i < g.size(); i++)
            paths[i] = g.path(path, 0, i);

        String[] expected = {"0", "0 -> 1", "0 -> 2", "0 -> 2 -> 3", "0 -> 1 -> 4", "0 -> 1 -> 4 -> 5", "0 -> 1 -> 4 -> 6"};

        assertArrayEquals(expected, paths);
    }

    @Test
    public void FloydPath()
    {
        String fileName = "GraphTests/test4.txt";
        Graph g = new Graph(fileName);
        
        int[][] cost = new int[g.size()][g.size()];
        int[][] path = new int[g.size()][g.size()];

        g.floydWarshall(path,cost);
        
        String[] paths = new String[g.size()];
        for (int i = 0; i < g.size(); i++)
            paths[i] = g.floydPath(path,0,i);

        String[] expected = {"0", "0 -> 1", "0 -> 2", "0 -> 2 -> 3", "0 -> 1 -> 4", "0 -> 1 -> 4 -> 5", "0 -> 1 -> 4 -> 6"};

        assertArrayEquals(expected, paths);
    }

    @Test
    public void avg100()
    {
        String fileName = "GraphTests/graph.txt";

        long avgdL = 0;
        long avgdM = 0;
        long avgdH = 0;

        long avgbellmanL = 0;
        long avgbellmanM = 0;
        long avgbellmanH = 0;

        long avgfloydL = 0;
        long avgfloydM = 0;
        long avgfloydH = 0;

        for (int i = 0; i < 100; i++) {
            GraphGenerator generator = new GraphGenerator(100, 0);
            Graph g = new Graph(fileName);

            int[] cost = new int[g.size()];
            long time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgdL += time;

            cost = new int[g.size()];
            time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgbellmanL += time;

            int[][] floydcosts = new int[g.size()][g.size()];
            time = System.currentTimeMillis();
            g.floydWarshall(new int[g.size()][g.size()], floydcosts);
            time = System.currentTimeMillis() - time;
            avgfloydL += time;
        }

        for (int i = 0; i < 100; i++) {
            GraphGenerator generator = new GraphGenerator(100, 0.5f);
            Graph g = new Graph(fileName);
            
            int[] cost = new int[g.size()];
            long time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgdM += time;

            cost = new int[g.size()];
            time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgbellmanM += time;

            int[][] floydcosts = new int[g.size()][g.size()];
            time = System.currentTimeMillis();
            g.floydWarshall(new int[g.size()][g.size()], floydcosts);
            time = System.currentTimeMillis() - time;
            avgfloydM += time;
        }

        for (int i = 0; i < 100; i++) {
            GraphGenerator generator = new GraphGenerator(100, 1);
            Graph g = new Graph(fileName);
            
            int[] cost = new int[g.size()];
            long time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgdH += time;

            cost = new int[g.size()];
            time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgbellmanH += time;

            int[][] floydcosts = new int[g.size()][g.size()];
            time = System.currentTimeMillis();
            g.floydWarshall(new int[g.size()][g.size()], floydcosts);
            time = System.currentTimeMillis() - time;
            avgfloydH += time;
        }

        System.out.println((double)avgdL / 100 + " " + (double)avgdM / 100 + " " + (double)avgdH / 100);
        System.out.println((double)avgbellmanL / 100 + " " + (double)avgbellmanM / 100 + " " + (double)avgbellmanH / 100);
        System.out.println((double)avgfloydL / 100 + " " + (double)avgfloydM / 100 + " " + (double)avgfloydH / 100);
    }


    @Test
    public void avg1000()
    {
        String fileName = "GraphTests/graph.txt";

        long avgdL = 0;
        long avgdM = 0;
        long avgdH = 0;

        long avgbellmanL = 0;
        long avgbellmanM = 0;
        long avgbellmanH = 0;

        long avgfloydL = 0;
        long avgfloydM = 0;
        long avgfloydH = 0;

        for (int i = 0; i < 100; i++) {
            GraphGenerator generator = new GraphGenerator(1000, 0);
            Graph g = new Graph(fileName);

            int[] cost = new int[g.size()];
            long time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgdL += time;

            cost = new int[g.size()];
            time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgbellmanL += time;

            int[][] floydcosts = new int[g.size()][g.size()];
            time = System.currentTimeMillis();
            g.floydWarshall(new int[g.size()][g.size()], floydcosts);
            time = System.currentTimeMillis() - time;
            avgfloydL += time;
        }

        for (int i = 0; i < 100; i++) {
            GraphGenerator generator = new GraphGenerator(1000, 0.5f);
            Graph g = new Graph(fileName);
            
            int[] cost = new int[g.size()];
            long time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgdM += time;

            cost = new int[g.size()];
            time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgbellmanM += time;

            int[][] floydcosts = new int[g.size()][g.size()];
            time = System.currentTimeMillis();
            g.floydWarshall(new int[g.size()][g.size()], floydcosts);
            time = System.currentTimeMillis() - time;
            avgfloydM += time;
        }

        for (int i = 0; i < 100; i++) {
            GraphGenerator generator = new GraphGenerator(1000, 1);
            Graph g = new Graph(fileName);
            
            int[] cost = new int[g.size()];
            long time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgdH += time;

            cost = new int[g.size()];
            time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgbellmanH += time;

            int[][] floydcosts = new int[g.size()][g.size()];
            time = System.currentTimeMillis();
            g.floydWarshall(new int[g.size()][g.size()], floydcosts);
            time = System.currentTimeMillis() - time;
            avgfloydH += time;
        }

        System.out.println((double)avgdL / 100 + " " + (double)avgdM / 100 + " " + (double)avgdH / 100);
        System.out.println((double)avgbellmanL / 100 + " " + (double)avgbellmanM / 100 + " " + (double)avgbellmanH / 100);
        System.out.println((double)avgfloydL / 100 + " " + (double)avgfloydM / 100 + " " + (double)avgfloydH / 100);
    }

    @Test
    public void avg10000()
    {
        String fileName = "GraphTests/graph.txt";

        long avgdL = 0;
        long avgdM = 0;
        long avgdH = 0;

        long avgbellmanL = 0;
        long avgbellmanM = 0;
        long avgbellmanH = 0;

        long avgfloydL = 0;
        long avgfloydM = 0;
        long avgfloydH = 0;

        for (int i = 0; i < 10; i++) {
            GraphGenerator generator = new GraphGenerator(10000, 0);
            Graph g = new Graph(fileName);

            int[] cost = new int[g.size()];
            long time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgdL += time;

            cost = new int[g.size()];
            time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgbellmanL += time;

            int[][] floydcosts = new int[g.size()][g.size()];
            time = System.currentTimeMillis();
            g.floydWarshall(new int[g.size()][g.size()], floydcosts);
            time = System.currentTimeMillis() - time;
            avgfloydL += time;
        }

        for (int i = 0; i < 10; i++) {
            GraphGenerator generator = new GraphGenerator(10000, 0.5f);
            Graph g = new Graph(fileName);
            
            int[] cost = new int[g.size()];
            long time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgdM += time;

            cost = new int[g.size()];
            time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgbellmanM += time;

            int[][] floydcosts = new int[g.size()][g.size()];
            time = System.currentTimeMillis();
            g.floydWarshall(new int[g.size()][g.size()], floydcosts);
            time = System.currentTimeMillis() - time;
            avgfloydM += time;
        }

        for (int i = 0; i < 10; i++) {
            GraphGenerator generator = new GraphGenerator(10000, 1);
            Graph g = new Graph(fileName);
            
            int[] cost = new int[g.size()];
            long time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgdH += time;

            cost = new int[g.size()];
            time = System.currentTimeMillis();
            g.dijkstra(0, cost, new int[g.size()]);
            time = System.currentTimeMillis() - time;
            avgbellmanH += time;

            int[][] floydcosts = new int[g.size()][g.size()];
            time = System.currentTimeMillis();
            g.floydWarshall(new int[g.size()][g.size()], floydcosts);
            time = System.currentTimeMillis() - time;
            avgfloydH += time;
        }

        System.out.println((double)avgdL / 100 + " " + (double)avgdM / 100 + " " + (double)avgdH / 100);
        System.out.println((double)avgbellmanL / 100 + " " + (double)avgbellmanM / 100 + " " + (double)avgbellmanH / 100);
        System.out.println((double)avgfloydL / 100 + " " + (double)avgfloydM / 100 + " " + (double)avgfloydH / 100);
    }

}