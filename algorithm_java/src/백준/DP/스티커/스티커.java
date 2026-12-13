package 백준.DP.스티커;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class 스티커 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st;
            int[][] dp = new int[2][n + 1];
            int[][] sticker = new int[2][n + 1];
            for (int row = 0; row < 2; row++) {
                st = new StringTokenizer(br.readLine());
                for (int j = 1; j <= n; j++) {
                    sticker[row][j] = Integer.parseInt(st.nextToken());
                }
            }
            dp[0][1] = sticker[0][1];
            dp[1][1] = sticker[1][1];
            for (int col = 2; col <= n; col++) {
                dp[0][col] = Math.max(dp[1][col - 1], dp[1][col - 2]) + sticker[0][col];
                dp[1][col] = Math.max(dp[0][col - 1], dp[0][col - 2]) + sticker[1][col];
            }
            sb.append(Math.max(dp[0][n], dp[1][n])).append("\n");
        }
        System.out.println(sb);
    }
}
