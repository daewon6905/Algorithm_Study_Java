package 백준.DP.내려가기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class 내려가기 {
    static int n;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        int[][] board = new int[n][3];
        for (int i = 0; i < n; i++) {
            String[] line = br.readLine().split(" ");
            for (int j = 0; j < 3; j++) {
                board[i][j] = Integer.parseInt(line[j]);
            }
        }
        sb.append(getMax(board));
        sb.append(" ");
        sb.append(getMin(board));
        System.out.println(sb);
    }

    static int getMax(int[][] board) {
        int[][] dp = new int[n][3];
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                dp[i][0] = board[i][0];
                dp[i][1] = board[i][1];
                dp[i][2] = board[i][2];
            }else{
                dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1]) + board[i][0];
                dp[i][1] = Math.max(dp[i - 1][0], Math.max(dp[i - 1][1], dp[i - 1][2])) + board[i][1];
                dp[i][2] = Math.max(dp[i - 1][1], dp[i - 1][2]) + board[i][2];
            }
        }
        return Math.max(dp[n - 1][0], Math.max(dp[n - 1][1], dp[n - 1][2]));
    }

    static int getMin(int[][] board) {
        int[][] dp = new int[n][3];
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                dp[i][0] = board[i][0];
                dp[i][1] = board[i][1];
                dp[i][2] = board[i][2];
            }else{
                dp[i][0] = Math.min(dp[i - 1][0], dp[i - 1][1]) + board[i][0];
                dp[i][1] = Math.min(dp[i - 1][0], Math.min(dp[i - 1][1], dp[i - 1][2])) + board[i][1];
                dp[i][2] = Math.min(dp[i - 1][1], dp[i - 1][2]) + board[i][2];
            }
        }
        return Math.min(dp[n - 1][0], Math.min(dp[n - 1][1], dp[n - 1][2]));
    }
}
