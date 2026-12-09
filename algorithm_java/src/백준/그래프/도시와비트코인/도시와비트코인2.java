package 백준.그래프.도시와비트코인;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class 도시와비트코인2 {
    static int[][]board;
    static int N;
    static int M;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        board = new int[M][N];
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        boolean[][] dp = new boolean[M][N];
        dp[0][0] = true;
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i][j] == 0 || (i==0 && j==0)) continue;
                boolean fromTop = i > 0 && dp[i - 1][j];
                boolean fromLeft = j > 0 && dp[i][j - 1];
                dp[i][j] = fromLeft || fromTop;
            }
        }
        System.out.println(dp[M-1][N-1] ? "Yes" : "No");
    }
}
