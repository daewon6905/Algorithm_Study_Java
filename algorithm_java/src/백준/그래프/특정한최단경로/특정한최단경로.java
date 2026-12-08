package 백준.그래프.특정한최단경로;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class 특정한최단경로 {
    static int N;
    static int E;
    static long INF = 2000000000;
    static List<List<int[]>> graph = new ArrayList<>();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        E = Integer.parseInt(st.nextToken());
        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < E; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int d = Integer.parseInt(st.nextToken());
            graph.get(a).add(new int[]{b,d});
            graph.get(b).add(new int[]{a,d});
        }
        st = new StringTokenizer(br.readLine());
        int c1 = Integer.parseInt(st.nextToken());
        int c2 = Integer.parseInt(st.nextToken());


        long r1 = dijkstra(1, c1) + dijkstra(c1, c2) + dijkstra(c2, N);
        long r2 = dijkstra(1, c2) + dijkstra(c2, c1) + dijkstra(c1, N);
        if (r1 >= INF && r2 >= INF) {
            System.out.println(-1);
            return;
        }
        System.out.println(Math.min(r1, r2));
    }

    static long dijkstra(int start, int target) {
        long[] dist = new long[N + 1];
        Arrays.fill(dist, INF);
        Queue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        dist[start] = 0;

        pq.offer(new int[]{start, 0});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0];
            int curDist = cur[1];
            if (dist[node] < curDist) continue;
            for (int[] next : graph.get(node)) {
                if (dist[next[0]] > curDist + next[1]) {
                    dist[next[0]] = curDist + next[1];
                    pq.offer(new int[]{next[0], curDist + next[1]});
                }
            }
        }
        return dist[target];
    }
}
