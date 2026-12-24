import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

class AlienDictionary {

  public List<Integer> topoSort(int V, List<List<Integer>> adj) {

    int[] indegree = new int[V];
    for (int i = 0; i < V; i++) {
      for (int it : adj.get(i)) {
        indegree[it]++;
      }
    }

    Queue<Integer> q = new LinkedList<>();
    for (int i = 0; i < V; i++) {
      if (indegree[i] == 0) {
        q.add(i);
      }
    }

    List<Integer> topo = new ArrayList<>();
    while (!q.isEmpty()) {
      int node = q.peek();
      q.remove();
      topo.add(node);

      for (int it : adj.get(node)) {
        indegree[it]--;
        if (indegree[it] == 0) {
          q.add(it);
        }
      }
    }

    return topo;

  }

  public String findOrder(String[] words) {

    Map<Character, Integer> map = new HashMap<>();
    Set<Character> chars = new HashSet<>();

    for (String word : words) {
      for (char ch : word.toCharArray()) {
        chars.add(ch);
      }
    }

    char[] alphabet = new char[chars.size()];

    int index = 0;
    for (char ch : chars) {
      map.put(ch, index);
      alphabet[index] = ch;
      index++;
    }

    List<List<Integer>> adj = new ArrayList<>();

    int alphabets = chars.size();

    for (int k = 0; k < alphabets; k++) {
      adj.add(new ArrayList<>());
    }

    for (int i = 0; i < words.length - 1; i++) {
      String str1 = words[i];
      String str2 = words[i + 1];
      int len = Math.min(str1.length(), str2.length());

      if (str1.length() > str2.length() && str1.startsWith(str2)) {
        return "";
      }

      for (int j = 0; j < len; j++) {
        if (str1.charAt(j) != str2.charAt(j)) {
          int u = map.get(str1.charAt(j));
          int v = map.get(str2.charAt(j));
          adj.get(u).add(v);
          break;
        }
      }
    }

    List<Integer> topo = topoSort(alphabets, adj);
    if (topo.size() != alphabets)
      return "";
    StringBuilder sb = new StringBuilder();
    for (int ch : topo) {
      sb.append(alphabet[ch]);
    }
    return sb.toString();

  }
}