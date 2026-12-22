import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class NumberOfConnectedCompInUDG {
  int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {

    Map<Integer, List<Integer>> graph = new HashMap<>();

    for (List<Integer> edge : edges) {
      graph.putIfAbsent(edge.get(0), new ArrayList<>());
      graph.putIfAbsent(edge.get(1), new ArrayList<>());
      graph.get(edge.get(0)).add(edge.get(1));
      graph.get(edge.get(1)).add(edge.get(0));
    }

    Set<Integer> visited = new HashSet<>();
    int components = 0;

    for (int i = 0; i < V; i++) {
      if (!visited.contains(i)) {
        components++;
        dfs(i, graph, visited);
      }
    }
    return components;
  }

  private void dfs(int node, Map<Integer, List<Integer>> graph, Set<Integer> visited) {
    if (visited.contains(node)) {
      return;
    }

    visited.add(node);
    for (int neighbor : graph.getOrDefault(node, new ArrayList<>())) {
      dfs(neighbor, graph, visited);
    }
  }
}
