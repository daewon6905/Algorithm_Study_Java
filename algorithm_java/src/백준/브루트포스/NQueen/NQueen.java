package 백준.브루트포스.NQueen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class NQueen {

    static int[] dr = new int[]{0, 1, 0, -1, 1, 1, -1, -1};
    static int[] dc = new int[]{1, 0, -1, 0, 1, -1, 1, -1};
    static int[][]board;
    static int N;
    static int answer = 0;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        board = new int[N][N];

        backtrack(0);
        System.out.println(answer);
    }

    static void backtrack(int r) {
        if(r == N){
            answer++;
            return;
        }
        for (int i = 0; i < N; i++) {
            if (check(r, i)) {
                board[r][i] = 1;
                backtrack(r+1);
                board[r][i] = 0;
            }
        }
    }

    static boolean check(int r, int c) {

        //위 직선
        for (int i = r-1; i >= 0; i--) {
            if (board[i][c] == 1) return false;
        }

        //왼쪽 대각 위
        for (int i = r - 1, j = c - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) return false;
        }

        //오른쪽 대각 위
        for (int i = r - 1, j = c + 1; i >= 0 && j < N; i--, j++) {
            if (board[i][j] == 1) return false;
        }

        return true;
    }
}
