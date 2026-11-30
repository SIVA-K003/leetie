// ──────────────────────────────────────────────────
// Problem  : 212. Word Search II
// Difficulty: Hard
// Tags     : Array, String, Backtracking, Trie, Matrix
// Link     : https://leetcode.com/problems/word-search-ii/
// Runtime  : 196 ms (beats 39%)
// Memory   : 46396000 (beats 85%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.ArrayList;
import java.util.List;

class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null; // Stores complete word at leaf/end node
    }

    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private int rows;
    private int cols;
    private List<String> result;

    public List<String> findWords(char[][] board, String[] words) {
        result = new ArrayList<>();
        if (board == null || board.length == 0 || words == null || words.length == 0) {
            return result;
        }

        TrieNode root = buildTrie(words);
        rows = board.length;
        cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int idx = board[r][c] - 'a';
                if (root.children[idx] != null) {
                    dfs(board, r, c, root);
                }
            }
        }

        return result;
    }

    private TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode curr = root;
            for (int i = 0; i < w.length(); i++) {
                int idx = w.charAt(i) - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.word = w;
        }
        return root;
    }

    private void dfs(char[][] board, int r, int c, TrieNode parent) {
        char ch = board[r][c];
        if (ch == '#') {
            return;
        }

        int idx = ch - 'a';
        TrieNode curr = parent.children[idx];
        if (curr == null) {
            return;
        }

        // Found a word: add to result and clear curr.word to avoid duplicates
        if (curr.word != null) {
            result.add(curr.word);
            curr.word = null;
        }

        // Mark current cell as visited in-place
        board[r][c] = '#';

        for (int[] dir : DIRS) {
            int nr = r + dir[0];
            int nc = c + dir[1];
            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && board[nr][nc] != '#') {
                dfs(board, nr, nc, curr);
            }
        }

        // Restore cell before backtracking
        board[r][c] = ch;
    }
}