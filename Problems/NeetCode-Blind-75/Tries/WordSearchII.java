import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class WordSearchII {

    class TrieNode {
        Map<Character, TrieNode> map = new HashMap<>();
        boolean isWord = false;
    }

    TrieNode trie = new TrieNode();
    List<String> res = new ArrayList<>();
    int m, n;
    char[][] board;
    boolean[][] visited;

    public List<String> findWords(char[][] board, String[] words) {
        // insert words onto the trie
        for(String word : words) {
            insertAtWord(word);
        }

        // for each character in board contains in trie, we do dfs
        this.m = board.length;
        this.n = board[0].length;
        this.board = board;
        for(int row = 0; row < m; row++) {
            for(int col = 0; col < n; col++) {
                visited = new boolean[m][n];
                dfs(row, col, new StringBuilder(), trie);
            }
        }
        return res;
    }

    private void dfs(int row, int col, StringBuilder sb, TrieNode curTrie) {
        // Base Case
        if(row < 0 || row == m || col < 0 || col == n) return;
        // Check if visited
        if(visited[row][col]) return;
        // check if current character is in the trie
        char curChar = board[row][col];
        if(!curTrie.map.containsKey(curChar)) return;
        sb.append(curChar);
        curTrie = curTrie.map.get(curChar);
        visited[row][col] = true;
        // add current string to the result if it is a word
        if(curTrie.isWord) {
            res.add(sb.toString());
            curTrie.isWord = false;
        }
        // DFS in all 4 directions
        dfs(row, col - 1, sb, curTrie);
        dfs(row - 1, col, sb, curTrie);
        dfs(row, col + 1, sb, curTrie);
        dfs(row + 1, col, sb, curTrie);
        // remove last element element - backtracking
        sb.setLength(sb.length() - 1);
        visited[row][col] = false;
    }

    private void insertAtWord(String word) {
        char[] arr = word.toCharArray();
        TrieNode curr = trie;
        for(char ch : arr) {
            if(!curr.map.containsKey(ch)) {
                curr.map.put(ch, new TrieNode());
            }
            curr = curr.map.get(ch);
        }
        curr.isWord = true;
    }
}