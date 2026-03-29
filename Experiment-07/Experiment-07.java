class Solution {
    boolean rec(int i, int j, int idx, char g[][], String k) {
        if (idx == k.length())
            return true;
        if (i < 0 || j < 0 || i >= g.length || j >= g[0].length || g[i][j] != k.charAt(idx))
            return false;
        char ch = g[i][j];
        g[i][j] = '#';
        boolean f = rec(i - 1, j, idx + 1, g, k) || rec(i + 1, j, idx + 1, g, k) || rec(i, j - 1, idx + 1, g, k)
                || rec(i, j + 1, idx + 1, g, k);
        g[i][j] = ch;
        return f;
    }

    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (rec(i, j, 0, board, word))
                    return true;
            }
        }
        return false;
    }
}