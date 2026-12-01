package 백준.구현.치킨배달;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class 치킨배달 {
    static int[][]board;
    static int places = 0;
    static int N;
    static int M;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        board = new int[N][N];
        List<int[]> chickenPlaces = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                int cur = Integer.parseInt(st.nextToken());
                if (cur == 2) {
                    chickenPlaces.add(new int[]{i, j});
                    places++;
                }
                board[i][j] = cur;
            }
        }
        List<List<int[]>> comb = new ArrayList<>();
        comb(0, new ArrayList<>(), chickenPlaces, comb);
        int answer = Integer.MAX_VALUE;
        for (List<int[]> C : comb) {
            int distance = 0;
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (board[i][j] == 1) {
                        distance += findMinDistance(i, j, C);
                    }
                }
            }
            answer = Math.min(answer, distance);
        }
        System.out.println(answer);
    }

    static int findMinDistance(int startR, int startC, List<int[]> C) {
        int minDistance = Integer.MAX_VALUE;
        for (int[] c : C) {
            int distance = Math.abs(startR - c[0]) + Math.abs(startC - c[1]);
            minDistance = Math.min(minDistance, distance);
        }

        return minDistance == Integer.MAX_VALUE ? -1 : minDistance;
    }

    static void comb(int start, List<int[]> tmp, List<int[]> chickenPlace, List<List<int[]>> comb) {
        if (tmp.size() == M) {
            comb.add(new ArrayList<>(tmp));
            return;
        }
        for (int i = start; i < places; i++) {
            tmp.add(chickenPlace.get(i));
            comb(i+1, tmp, chickenPlace,comb);
            tmp.remove(tmp.size()-1);
        }
    }
}
