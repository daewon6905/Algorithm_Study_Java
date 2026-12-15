package 백준.DP.파이프옮기기1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class 파이프옮기기1 {
    static int[][] board;
    static int n;
    static int answer = 0;

     public static void main(String[] args) throws IOException {
         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
         n = Integer.parseInt(br.readLine());

         board = new int[n][n];
         for (int i = 0; i < n; i++) {
             String[] line = br.readLine().split(" ");
             for (int j = 0; j < n; j++) {
                 board[i][j] = Integer.parseInt(line[j]);
             }
         }
         dfs(0,1,0);
         System.out.println(answer);
     }

    static void dfs(int r, int c, int type) {
        if (r == n-1 && c == n-1) {
            answer++;
            return;
        }
        if ((type == 0 || type == 2) && c + 1 < n && board[r][c + 1] != 1) {
            dfs(r, c + 1, 0);
        }
        if ((type == 1 || type == 2) && r + 1 < n && board[r + 1][c] != 1) {
            dfs(r + 1, c, 1);
        }
        if ((r + 1 < n && c + 1 < n) && board[r + 1][c] != 1 && board[r + 1][c + 1] != 1 && board[r][c + 1] != 1) {
            dfs(r + 1, c + 1, 2);
        }
    }
}
