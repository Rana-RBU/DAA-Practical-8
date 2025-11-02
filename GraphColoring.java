import java.util.Arrays;

public class GraphColoring {

    private int V;
    private int m;
    private int[][] graph;
    private int[] color;

    public GraphColoring(int[][] graph, int m) {
        this.V = graph.length;
        this.graph = graph;
        this.m = m;
        this.color = new int[V];
        Arrays.fill(color, 0);
    }

    public void solve() {
        if (!solveRecursive(0)) {
            System.out.println("No solution exists for m = " + m + " colors");
            System.out.println("---");
        }
    }

    private boolean solveRecursive(int v) {
        if (v == V) {
            printSolution();
            return true;
        }

        for (int c = 1; c <= m; c++) {
            if (isSafe(v, c)) {
                color[v] = c;

                if (solveRecursive(v + 1)) {
                    return true;
                }

                color[v] = 0;
            }
        }
        return false;
    }

    private boolean isSafe(int v, int c) {
        for (int i = 0; i < V; i++) {
            if (graph[v][i] == 1 && color[i] == c) {
                return false;
            }
        }
        return true;
    }

    private void printSolution() {
        System.out.println("Solution found for m = " + m + " colors:");
        for (int i = 0; i < V; i++) {
            System.out.println("Vertex " + i + " -> Color " + color[i]);
        }
        System.out.println("---");
    }

    public static void main(String[] args) {

        int[][] graph1 = {
                {0, 1, 1, 0, 0, 0},
                {1, 0, 0, 1, 0, 0},
                {1, 0, 0, 0, 1, 0},
                {0, 1, 0, 0, 0, 1},
                {0, 0, 1, 0, 0, 1},
                {0, 0, 0, 1, 1, 0}
        };

        System.out.println("Testing Graph 1 (6 vertices):");
        GraphColoring gc1_m2 = new GraphColoring(graph1, 2);
        gc1_m2.solve();

        int[][] graph2 = {
                {0, 1, 1, 1, 1},
                {1, 0, 1, 1, 1},
                {1, 1, 0, 1, 1},
                {1, 1, 1, 0, 1},
                {1, 1, 1, 1, 0}
        };

        System.out.println("Testing Graph 2 (K5 - 5 vertices):");

        System.out.println("Attempting with m = 4 colors:");
        GraphColoring gc2_m4 = new GraphColoring(graph2, 4);
        gc2_m4.solve();

        System.out.println("Attempting with m = 5 colors:");
        GraphColoring gc2_m5 = new GraphColoring(graph2, 5);
        gc2_m5.solve();
    }
}
