package 백준.백트래킹.스도쿠;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class 스도쿠 {
    static char[][] board = new char[9][9];
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        for (int i = 0; i < 9; i++) {
            String line = br.readLine();
            for (int j = 0; j < 9; j++) {
                board[i][j] = line.charAt(j);
            }
        }
        backtrack(0);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            sb.append(board[i]).append('\n');
        }
        System.out.print(sb);
    }

    static boolean isValid(int r, int c, int num) {
        for (int i = 0; i < 9; i++) {
            if (board[i][c] - '0' == num) return false;
            if (board[r][i] - '0'  == num) return false;
            int nr = 3*(r/3) + i/3;
            int nc = 3*(c/3) + i%3;
            if(board[nr][nc] == num + '0') return false;
        }
        return true;
    }

    static boolean backtrack(int idx) {
        if (idx == 81) {
            return true;
        }
        int r = idx / 9;
        int c = idx % 9;
        if (board[r][c] != '0') {
            return backtrack(idx + 1);
        }
        for (int i = 1; i <= 9; i++) {
            if (isValid(r, c, i)) {
                board[r][c] = (char) (i + '0');
                if (backtrack(idx + 1)) {
                    return true;
                }
                board[r][c] = '0';
            }
        }
        return false;
    }
}
