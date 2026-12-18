package 백준.구현.로봇청소기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class 로봇청소기 {
    static int[] dr = new int[]{-1, 0, 1, 0};
    static int[] dc = new int[]{0, 1, 0, -1};
    static int n;
    static int m;
    static int sr;
    static int sc;
    static int startDir;
    static int cleaned = 0;
    static int[][]room;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        room = new int[n][m];
        st = new StringTokenizer(br.readLine());
        sr = Integer.parseInt(st.nextToken());
        sc = Integer.parseInt(st.nextToken());
        startDir = Integer.parseInt(st.nextToken());
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                room[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        recurse(sr, sc, startDir);

        System.out.println(cleaned);
    }

    static void recurse(int r, int c, int dir) {
        if (room[r][c] == 0) {
            room[r][c] = 2;
            cleaned++;
        }
        boolean flag = false;
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];
            if (nr >= 0 && nr < n && nc >= 0 && nc < m && room[nr][nc] == 0) {
                flag = true;
            }
        }
        if (!flag){
            int nr = r + dr[(dir + 2) % 4];
            int nc = c + dc[(dir + 2) % 4];
            if (nr >= 0 && nr < n && room[nr][c] != 1) {
                recurse(nr, nc, dir);
            }
        }else {
            int ndir = (dir + 3) % 4;
            int nr = r + dr[ndir];
            int nc = c + dc[ndir];
            if (nr >= 0 && nr < n && nc >= 0 && nc < m && room[nr][nc] == 0) {
                recurse(nr, nc, ndir);
            }else if(nr >= 0 && nr < n && nc >= 0 && nc < m && room[nr][nc] != 0){
                recurse(r, c, ndir);
            }
        }

    }

}
