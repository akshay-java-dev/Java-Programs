public class DFSExample {

    static void dfs(int[][] graph, int node,
                    boolean[] visited) {

        visited[node] = true;

        System.out.print(node + " ");

        for (int next : graph[node]) {

            if (!visited[next]) {
                dfs(graph, next, visited);
            }
        }
    }

    public static void main(String[] args) {

        int[][] graph = {
            {1, 2},
            {0, 3},
            {0, 4},
            {1},
            {2}
        };

        boolean[] visited = new boolean[5];

        dfs(graph, 0, visited);
    }
}
