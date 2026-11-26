class WordSearch {
  public boolean exist(char[][] board, String word) {
    for (int r = 0; r < board.length; r++) {
      for (int c = 0; c < board[0].length; c++) {
        if (board[r][c] == word.charAt(0)) {
          boolean exists = dfs(board, r, c, word, 0);
          if (exists)
            return true;
        }
      }
    }
    return false;
  }

  public boolean dfs(char[][] board, int r, int c, String word, int wordIndex) {
    // base case - word found
    if (wordIndex == word.length())
      return true;

    // out of bound case
    if (r < 0 || r >= board.length || c < 0 || c >= board[0].length)
      return false;

    // invalid case
    if (board[r][c] == ' ' || board[r][c] != word.charAt(wordIndex))
      return false;

    // target char found - mark it
    char ch = board[r][c];
    board[r][c] = ' ';

    // dfs in all directions - any returns true -> word found
    if (dfs(board, r - 1, c, word, wordIndex + 1) || dfs(board, r, c + 1, word, wordIndex + 1) ||
        dfs(board, r + 1, c, word, wordIndex + 1) || dfs(board, r, c - 1, word, wordIndex + 1)) {
      return true;
    }

    // word not found - backtrack
    board[r][c] = ch;
    return false;
  }
}