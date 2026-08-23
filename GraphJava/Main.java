import java.util.*;

public class Main {

    // =========================================================
    // Graph using Adjacency List
    // =========================================================

    static class Graph {

        int vertices;
        List<List<Integer>> adj;

        Graph(int vertices) {

            this.vertices = vertices;

            adj = new ArrayList<>();

            for (int i = 0; i < vertices; i++) {
                adj.add(new ArrayList<>());
            }
        }

        // Add edge for undirected graph
        void addEdge(int u, int v) {

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // Add edge for directed graph
        void addDirectedEdge(int u, int v) {

            adj.get(u).add(v);
        }

        void printGraph() {

            for (int i = 0; i < vertices; i++) {

                System.out.print(i + " -> ");

                for (int node : adj.get(i)) {
                    System.out.print(node + " ");
                }

                System.out.println();
            }
        }
    }


    // =========================================================
    // 1. Represent Graph Using Adjacency Matrix
    // =========================================================

    static int[][] createAdjacencyMatrix(
            int vertices,
            int[][] edges) {

        int[][] matrix =
                new int[vertices][vertices];

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            matrix[u][v] = 1;
            matrix[v][u] = 1;
        }

        return matrix;
    }


    // =========================================================
    // 2. Represent Graph Using Adjacency List
    // =========================================================

    static Graph createAdjacencyList(
            int vertices,
            int[][] edges) {

        Graph graph =
                new Graph(vertices);

        for (int[] edge : edges) {

            graph.addEdge(
                    edge[0],
                    edge[1]
            );
        }

        return graph;
    }


    // =========================================================
    // 3. BFS Traversal
    // =========================================================

    static void BFS(
            Graph graph,
            int start) {

        boolean[] visited =
                new boolean[graph.vertices];

        Queue<Integer> queue =
                new LinkedList<>();

        visited[start] = true;

        queue.add(start);

        while (!queue.isEmpty()) {

            int current =
                    queue.poll();

            System.out.print(
                    current + " "
            );

            for (int neighbor :
                    graph.adj.get(current)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;

                    queue.add(neighbor);
                }
            }
        }
    }


    // =========================================================
    // 4. DFS Traversal
    // =========================================================

    static void DFS(
            Graph graph,
            int start) {

        boolean[] visited =
                new boolean[graph.vertices];

        DFSRecursive(
                graph,
                start,
                visited
        );
    }


    static void DFSRecursive(
            Graph graph,
            int current,
            boolean[] visited) {

        visited[current] = true;

        System.out.print(
                current + " "
        );

        for (int neighbor :
                graph.adj.get(current)) {

            if (!visited[neighbor]) {

                DFSRecursive(
                        graph,
                        neighbor,
                        visited
                );
            }
        }
    }


    // =========================================================
    // 5. Detect Cycle in Undirected Graph
    // =========================================================

    static boolean hasCycleUndirected(
            Graph graph) {

        boolean[] visited =
                new boolean[graph.vertices];

        for (int i = 0;
             i < graph.vertices;
             i++) {

            if (!visited[i]) {

                if (dfsCycleUndirected(
                        graph,
                        i,
                        -1,
                        visited
                )) {

                    return true;
                }
            }
        }

        return false;
    }


    static boolean dfsCycleUndirected(
            Graph graph,
            int current,
            int parent,
            boolean[] visited) {

        visited[current] = true;

        for (int neighbor :
                graph.adj.get(current)) {

            if (!visited[neighbor]) {

                if (dfsCycleUndirected(
                        graph,
                        neighbor,
                        current,
                        visited
                )) {

                    return true;
                }

            } else if (neighbor != parent) {

                return true;
            }
        }

        return false;
    }


    // =========================================================
    // 6. Detect Cycle in Directed Graph
    // =========================================================

    static boolean hasCycleDirected(
            Graph graph) {

        boolean[] visited =
                new boolean[graph.vertices];

        boolean[] recursionStack =
                new boolean[graph.vertices];

        for (int i = 0;
             i < graph.vertices;
             i++) {

            if (!visited[i]) {

                if (dfsCycleDirected(
                        graph,
                        i,
                        visited,
                        recursionStack
                )) {

                    return true;
                }
            }
        }

        return false;
    }


    static boolean dfsCycleDirected(
            Graph graph,
            int current,
            boolean[] visited,
            boolean[] recursionStack) {

        visited[current] = true;

        recursionStack[current] = true;

        for (int neighbor :
                graph.adj.get(current)) {

            if (!visited[neighbor]) {

                if (dfsCycleDirected(
                        graph,
                        neighbor,
                        visited,
                        recursionStack
                )) {

                    return true;
                }

            } else if (recursionStack[neighbor]) {

                return true;
            }
        }

        recursionStack[current] = false;

        return false;
    }


    // =========================================================
    // 7. Find Connected Components
    // =========================================================

    static int countConnectedComponents(
            Graph graph) {

        boolean[] visited =
                new boolean[graph.vertices];

        int count = 0;

        for (int i = 0;
             i < graph.vertices;
             i++) {

            if (!visited[i]) {

                count++;

                DFSComponent(
                        graph,
                        i,
                        visited
                );
            }
        }

        return count;
    }


    static void DFSComponent(
            Graph graph,
            int current,
            boolean[] visited) {

        visited[current] = true;

        for (int neighbor :
                graph.adj.get(current)) {

            if (!visited[neighbor]) {

                DFSComponent(
                        graph,
                        neighbor,
                        visited
                );
            }
        }
    }


    // =========================================================
    // 8. Shortest Path in Unweighted Graph
    // =========================================================

    static int shortestPath(
            Graph graph,
            int source,
            int destination) {

        int[] distance =
                new int[graph.vertices];

        Arrays.fill(
                distance,
                -1
        );

        Queue<Integer> queue =
                new LinkedList<>();

        distance[source] = 0;

        queue.add(source);

        while (!queue.isEmpty()) {

            int current =
                    queue.poll();

            if (current == destination) {
                return distance[current];
            }

            for (int neighbor :
                    graph.adj.get(current)) {

                if (distance[neighbor] == -1) {

                    distance[neighbor] =
                            distance[current] + 1;

                    queue.add(neighbor);
                }
            }
        }

        return -1;
    }


    // =========================================================
    // 9. Topological Sorting
    // Kahn's Algorithm
    // =========================================================

    static List<Integer> topologicalSort(
            Graph graph) {

        int[] indegree =
                new int[graph.vertices];

        // Calculate indegree
        for (int i = 0;
             i < graph.vertices;
             i++) {

            for (int neighbor :
                    graph.adj.get(i)) {

                indegree[neighbor]++;
            }
        }


        Queue<Integer> queue =
                new LinkedList<>();

        // Add nodes with indegree 0
        for (int i = 0;
             i < graph.vertices;
             i++) {

            if (indegree[i] == 0) {

                queue.add(i);
            }
        }


        List<Integer> result =
                new ArrayList<>();


        while (!queue.isEmpty()) {

            int current =
                    queue.poll();

            result.add(current);

            for (int neighbor :
                    graph.adj.get(current)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {

                    queue.add(neighbor);
                }
            }
        }


        // Cycle exists
        if (result.size()
                != graph.vertices) {

            return new ArrayList<>();
        }

        return result;
    }


    // =========================================================
    // 10. Number of Islands
    // =========================================================

    static int numIslands(
            char[][] grid) {

        if (grid == null
                || grid.length == 0) {

            return 0;
        }

        int rows =
                grid.length;

        int columns =
                grid[0].length;

        int count = 0;

        for (int i = 0;
             i < rows;
             i++) {

            for (int j = 0;
                 j < columns;
                 j++) {

                if (grid[i][j] == '1') {

                    count++;

                    dfsIsland(
                            grid,
                            i,
                            j
                    );
                }
            }
        }

        return count;
    }


    static void dfsIsland(
            char[][] grid,
            int row,
            int column) {

        int rows =
                grid.length;

        int columns =
                grid[0].length;

        // Boundary check
        if (row < 0
                || row >= rows
                || column < 0
                || column >= columns) {

            return;
        }

        // Water or already visited
        if (grid[row][column] != '1') {
            return;
        }

        // Mark as visited
        grid[row][column] = '0';

        // Up
        dfsIsland(
                grid,
                row - 1,
                column
        );

        // Down
        dfsIsland(
                grid,
                row + 1,
                column
        );

        // Left
        dfsIsland(
                grid,
                row,
                column - 1
        );

        // Right
        dfsIsland(
                grid,
                row,
                column + 1
        );
    }


    // =========================================================
    // Print Matrix
    // =========================================================

    static void printMatrix(
            int[][] matrix) {

        for (int i = 0;
             i < matrix.length;
             i++) {

            for (int j = 0;
                 j < matrix[i].length;
                 j++) {

                System.out.print(
                        matrix[i][j] + " "
                );
            }

            System.out.println();
        }
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== GRAPH PROGRAMS ==========\n"
        );


        // -----------------------------------------------------
        // Graph:
        //
        //       0
        //      / \
        //     1   2
        //     |   |
        //     3---4
        //          \
        //           5
        // -----------------------------------------------------

        int vertices = 6;

        int[][] edges = {

                {0, 1},
                {0, 2},
                {1, 3},
                {2, 4},
                {3, 4},
                {4, 5}
        };


        // -----------------------------------------------------
        // 1. Adjacency Matrix
        // -----------------------------------------------------

        int[][] matrix =
                createAdjacencyMatrix(
                        vertices,
                        edges
                );

        System.out.println(
                "1. Adjacency Matrix:"
        );

        printMatrix(matrix);


        // -----------------------------------------------------
        // 2. Adjacency List
        // -----------------------------------------------------

        Graph graph =
                createAdjacencyList(
                        vertices,
                        edges
                );

        System.out.println(
                "\n2. Adjacency List:"
        );

        graph.printGraph();


        // -----------------------------------------------------
        // 3. BFS
        // -----------------------------------------------------

        System.out.print(
                "\n3. BFS Traversal: "
        );

        BFS(graph, 0);

        System.out.println();


        // -----------------------------------------------------
        // 4. DFS
        // -----------------------------------------------------

        System.out.print(
                "4. DFS Traversal: "
        );

        DFS(graph, 0);

        System.out.println();


        // -----------------------------------------------------
        // 5. Cycle in Undirected Graph
        // -----------------------------------------------------

        System.out.println(
                "5. Cycle in Undirected Graph: "
                        + hasCycleUndirected(
                                graph
                        )
        );


        // -----------------------------------------------------
        // 6. Cycle in Directed Graph
        // -----------------------------------------------------

        Graph directedGraph =
                new Graph(4);

        directedGraph.addDirectedEdge(0, 1);
        directedGraph.addDirectedEdge(1, 2);
        directedGraph.addDirectedEdge(2, 3);

        System.out.println(
                "6. Cycle in Directed Graph: "
                        + hasCycleDirected(
                                directedGraph
                        )
        );


        // -----------------------------------------------------
        // 7. Connected Components
        // -----------------------------------------------------

        Graph disconnectedGraph =
                new Graph(7);

        disconnectedGraph.addEdge(0, 1);
        disconnectedGraph.addEdge(1, 2);

        disconnectedGraph.addEdge(3, 4);

        disconnectedGraph.addEdge(5, 6);

        System.out.println(
                "7. Connected Components: "
                        + countConnectedComponents(
                                disconnectedGraph
                        )
        );


        // -----------------------------------------------------
        // 8. Shortest Path
        // -----------------------------------------------------

        int distance =
                shortestPath(
                        graph,
                        0,
                        5
                );

        System.out.println(
                "8. Shortest Path 0 -> 5: "
                        + distance
        );


        // -----------------------------------------------------
        // 9. Topological Sort
        // -----------------------------------------------------

        Graph dag =
                new Graph(6);

        dag.addDirectedEdge(5, 2);
        dag.addDirectedEdge(5, 0);
        dag.addDirectedEdge(4, 0);
        dag.addDirectedEdge(4, 1);
        dag.addDirectedEdge(2, 3);
        dag.addDirectedEdge(3, 1);

        List<Integer> topo =
                topologicalSort(dag);

        System.out.println(
                "9. Topological Sort: "
                        + topo
        );


        // -----------------------------------------------------
        // 10. Number of Islands
        // -----------------------------------------------------

        char[][] grid = {

                {'1', '1', '0', '0', '0'},

                {'1', '1', '0', '0', '0'},

                {'0', '0', '1', '0', '0'},

                {'0', '0', '0', '1', '1'}
        };

        int islands =
                numIslands(grid);

        System.out.println(
                "10. Number of Islands: "
                        + islands
        );
    }
}