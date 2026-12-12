package 백준.DP.정수삼각형;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class 정수삼각형 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            if (i == 0) {
                dp[0][0] = Integer.parseInt(st.nextToken());
            }else{
                for (int j = 0; j < i+1; j++) {
                    int cur = Integer.parseInt(st.nextToken());
                    if (j == 0) {
                        dp[i][j] = cur + dp[i - 1][j];
                    }else if(j == i){
                        dp[i][j] = cur + dp[i - 1][j - 1];
                    } else{
                        dp[i][j] = cur + Math.max(dp[i - 1][j], dp[i - 1][j - 1]);
                    }
                }
            }
        }
        Arrays.sort(dp[n-1]);
        System.out.println(dp[n-1][n-1]);
    }
}
