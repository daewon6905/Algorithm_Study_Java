package 백준.그래프.트리의부모찾기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class 트리의부모찾기 {
    static List<List<Integer>> tree = new ArrayList<>();
    static int[]parents;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        for (int i = 0; i <= n; i++) {
            tree.add(new ArrayList<>());
        }
        StringTokenizer st;
        parents = new int[n + 1];
        for (int i = 1; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            tree.get(a).add(b);
            tree.get(b).add(a);
        }
        dfs(1, 0);
        for (int i = 2; i <= n; i++) {
            System.out.println(parents[i]);
        }
    }

    static void dfs(int node, int parent) {
        for (int next : tree.get(node)) {
            if (next == parent) continue;
            parents[next] = node;
            dfs(next, node);
        }
    }
}
