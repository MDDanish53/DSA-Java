import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// Definition for a Node.
class Node {
  public int val;
  public List<Node> neighbors;

  public Node() {
    val = 0;
    neighbors = new ArrayList<>();
  }

  public Node(int _val) {
    val = _val;
    neighbors = new ArrayList<>();
  }

  public Node(int _val, ArrayList<Node> _neighbors) {
    val = _val;
    neighbors = _neighbors;
  }
}

public class CloneGraph {
  public Node cloneGraph(Node node) {
    if (node == null) {
      return null;
    }
    HashMap<Node, Node> map = new HashMap<>(); // <org_node, cloned_node>
    return cloneUtil(node, map);
  }

  public Node cloneUtil(Node node, HashMap<Node, Node> map) {
    Node newNode = new Node(node.val);

    map.put(node, newNode);

    for (Node neighbor : node.neighbors) {
      if (!map.containsKey(neighbor)) {
        newNode.neighbors.add(cloneUtil(neighbor, map));
      } else {
        newNode.neighbors.add(map.get(neighbor));
      }
    }

    return newNode;
  }
}