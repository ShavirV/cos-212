public class GraphOperations {

    public static String DFS(Graph g) {
        //need to account for an empty graph case
        if (g.length() == 0) {
            return "";
        }

        //couldnt handle disconnected graphs so iterate through all nodes
        //since we only acconnt for nodes reachable from 0 which is not always all 
        boolean[] visited = new boolean[g.length()];
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < g.length(); i++) {
            if (!visited[i]) {
             dfsHelper(g, i, visited, result);
            }
        }

        return result.toString();
    }

    private static void dfsHelper(Graph g, int vertex, boolean[] visited, StringBuilder result){
        visited[vertex] = true;
        result.append(vertex).append(" ");//always append a string

        //recursively call on all non visited indexes
        for (int i = 0; i < g.length(); i++){
            if (g.getEdge(vertex, i) != null && !visited[i]){
                dfsHelper(g, i, visited, result);
            }
        }
    }

    public static String BFS(Graph g){
        if (g.length() == 0) {
            return "";
        }
        boolean[] visited = new boolean[g.length()];
    Queue q = new Queue();
    StringBuilder result = new StringBuilder();

    for (int i = 0; i < g.length(); i++) {
        if (!visited[i]) {
            visited[i] = true;
            q.enqueue(i);

            while (q.peak() != null){
                int curr = q.dequeue();
                result.append(curr).append(" ");

            for (int j = 0; j < g.length(); j++){
                if (g.getEdge(curr, j) != null && !visited[j]){
                    visited[j] = true;
                    q.enqueue(j);
                }
            }
            }
        }
    }

    return result.toString();
    }

    public static String IterativeTopologicalSort(Graph g){
       if (g.length() == 0) {
            return "";
        }
        int[] inDegree = new int[g.length()];
        for (int i = 0; i < g.length(); i++){

            for (int j = 0; j < g.length(); j++){
                if (g.getEdge(i, j) != null){
                    inDegree[j]++;
                }
           }
        }

        Queue q = new Queue();
        for (int i = 0; i < g.length(); i++){
            if (inDegree[i] == 0)
                q.enqueue(i);
        }

        int count = 0;
        StringBuilder result = new StringBuilder();

        while (q.peak() != null){
            int u = q.dequeue();
            result.append(u).append(" ");
            count++;

            for (int v = 0; v < g.length(); v++){
                if (g.getEdge(u, v) != null){
                    inDegree[v]--;
                    if (inDegree[v] == 0) q.enqueue(v);
                }
            }
        }   

        //handle cycles by checking if our sort counted nodes multiple times
        if (count != g.length()) {
            return "Cycle Detected";
        }

        return result.toString();
    }

    //i hope this is easy theres so much due :(
    public static String shortestPath(Graph g, int startVertex, int endVertex){
        // if (g.length() == 0) {
        //     return "";
        // }
        int n = g.length();

        if (startVertex < 0|| startVertex >= n || endVertex < 0 || endVertex >= n ){
            return "Invalid vertex";
        }

        int[] dist = new int[n];
        int[] pred = new int[n];
        boolean[] inQueue = new boolean[n];

        for (int i = 0; i < n; i++){
            dist[i] = Integer.MAX_VALUE;
            pred[i] = -1;
        }

        dist[startVertex] = 0;

        Queue q = new Queue();
        q.enqueue(startVertex);
        inQueue[startVertex] = true;

        while (q.peak() != null){
            int u = q.dequeue();
            inQueue[u] = false;

            for (int v = 0; v < n; v++){
                Integer weight = g.getEdge(u, v);
                //ude .MAX_VALUE to check for infinite distances (ie no path to get there)
                if (weight != null && dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]){
                    dist[v] = dist[u] + weight;
                    pred[v] = u;
                    if (!inQueue[v]){
                        q.enqueue(v);
                        inQueue[v] = true;
                    }
                }
            }
        }

        if (dist[endVertex] == Integer.MAX_VALUE){
            return "No path";
        }

        //reconstruct path, use FILO stack
        int[] stack = new int[n];
        int idx = 0;
        int crawl = endVertex;

        while (crawl != -1){
            stack[idx++] = crawl;
            crawl = pred[crawl];
        }
        StringBuilder path = new StringBuilder();
        for (int i = idx - 1; i >= 0; i--){
            path.append(stack[i]).append(" ");
        }
        return path.toString();
    }
}
