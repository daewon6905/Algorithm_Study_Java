package 공부하다알게된알고리즘.플로이드워셜;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * 모든 정점 쌍 사이의 최단거리 구하는 알고리즘
 * 음수 가중치가 있어도 가능하지만 음수 사이클은 안됨(무방향 그래프에서는 음수 가중치가 있으면 음수 사이클 발생)
 * O(n^3)의 시간복잡도
 * 거쳐가는 노드가(k) 3중 for문의 가장 바깥 쪽이여야함.
 */
public class 플로이드워셜 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int node = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());

        int [][]adj = new int[node+1][node+1];

        for(int i = 0; i <= node; i++) {
            Arrays.fill(adj[i], 100_000_000);
            adj[i][i] = 0;
        }

        StringTokenizer st;
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            adj[start][end] = cost;
            adj[end][start] = cost;
        }

        for(int k = 1; k <= node; k++) {
            for(int i = 1; i <= node; i++) {
                for(int j = 1; j <= node; j++) {
                    adj[i][j] = Math.min(adj[i][j], adj[i][k] + adj[k][j]);
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= node; i++) {
            for(int j = 1; j <= node; j++) {
                if(i == j) sb.append("\\ ");
                else sb.append(adj[i][j]+" ");
            }
            sb.deleteCharAt(sb.length()-1).append("\n");
        }

        System.out.println(sb.toString().trim());
    }
}
