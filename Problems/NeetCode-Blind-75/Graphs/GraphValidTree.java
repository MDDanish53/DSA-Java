import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class GraphValidTree {
  public boolean isTree(int V, int[][] edges) {

    if (V == 0)
      return true;

    List<List<Integer>> adjList = new ArrayList<>();

    for (int i = 0; i < V; i++) {
      adjList.add(new ArrayList<>());
    }

    for (int[] edge : edges) {
      adjList.get(edge[0]).add(edge[1]);
      adjList.get(edge[1]).add(edge[0]);
    }

    Set<Integer> visited = new HashSet<>();
    return dfs(0, -1, adjList, visited) && V == visited.size();
  }

  public boolean dfs(int curr, int prev, List<List<Integer>> adjList, Set<Integer> visited) {

    if (visited.contains(curr))
      return false;

    visited.add(curr);

    for (int neighbor : adjList.get(curr)) {
      if (neighbor == prev)
        continue;
      if (!dfs(neighbor, curr, adjList, visited))
        return false;
    }

    return true;
  }
}