public class AdjacencyMatrix {

    public static void main(String[] args) {

        int[][] graph = new int[5][5];

        addEdge(graph, 0, 1);
        addEdge(graph, 0, 2);
        addEdge(graph, 1, 3);
        addEdge(graph, 2, 4);

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 5; j++) {

                System.out.print(graph[i][j] + " ");
            }

            System.out.println();
        }
    }

    static void addEdge(int[][] graph, int u, int v) {

        graph[u][v] = 1;
        graph[v][u] = 1;
    }
}
