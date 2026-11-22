class TrieNode {
  TrieNode trieNode[];
  boolean wordEnd;

  TrieNode() {
    trieNode = new TrieNode[26];
    wordEnd = false;
  }

  boolean containsChar(char ch) {
    return trieNode[ch - 'a'] != null;
  }

  void add(char ch) {
    trieNode[ch - 'a'] = new TrieNode();
  }

  TrieNode getChar(char ch) {
    return trieNode[ch - 'a'];
  }

  void markWordEnd() {
    wordEnd = true;
  }

  boolean isWordEnd() {
    return wordEnd;
  }
}

class ImplTriePrefixTree {
  TrieNode root;

  public ImplTriePrefixTree() {
    root = new TrieNode();
  }

  public void insert(String word) {
    TrieNode temp = root;
    for (char ch : word.toCharArray()) {
      if (!temp.containsChar(ch)) {
        temp.add(ch);
      }
      temp = temp.getChar(ch);
    }
    temp.markWordEnd();
  }

  public boolean search(String word) {
    TrieNode temp = root;
    for (char ch : word.toCharArray()) {
      if (!temp.containsChar(ch)) {
        return false;
      }
      temp = temp.getChar(ch);
    }
    return temp.isWordEnd();
  }

  public boolean startsWith(String prefix) {
    TrieNode temp = root;
    for (char ch : prefix.toCharArray()) {
      if (!temp.containsChar(ch)) {
        return false;
      }
      temp = temp.getChar(ch);
    }
    return true;
  }
}

/**
 * Your ImplTriePrefixTree(Trie) object will be instantiated and called as such:
 * ImplTriePrefixTree obj = new ImplTriePrefixTree();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */