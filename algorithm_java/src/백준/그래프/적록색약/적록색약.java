package 백준.그래프.적록색약;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

public class 적록색약 {
    static int[] dr = new int[]{0, 1, 0, -1};
    static int[] dc = new int[]{1, 0, -1, 0};
    static int N;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        char[][] board = new char[N][N];
        char[][] board2 = new char[N][N];
        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < N; j++) {
                char c = line.charAt(j);
                board[i][j] = c;
                if (c == 'G'){
                    board2[i][j] = 'R';
                }else{
                    board2[i][j] = c;
                }
            }
        }
        boolean[][] visited = new boolean[N][N];
        boolean[][] visited2 = new boolean[N][N];
        int answer1 = 0;
        int answer2 = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!visited[i][j]){
                    bfs(i,j,board,visited);
                    answer1++;
                }
                if (!visited2[i][j]){
                    bfs(i,j,board2, visited2);
                    answer2++;
                }
            }
        }
        System.out.println(answer1 + " " + answer2);
    }

    static void bfs(int sr, int sc, char[][]board, boolean[][]visited){
        Queue<int[]> queue = new ArrayDeque<>();
        visited[sr][sc] = true;
        queue.offer(new int[]{sr, sc});
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int r = cur[0];
            int c = cur[1];
            char color = board[r][c];
            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];
                if (nr >= 0 && nr < N && nc >= 0 && nc < N) {
                    if (!visited[nr][nc] && color == board[nr][nc]){
                        visited[nr][nc] = true;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
        }
    }
}
