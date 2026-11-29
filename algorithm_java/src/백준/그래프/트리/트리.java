package 백준.그래프.트리;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class 트리 {
    static int N;
    static List<List<Integer>> tree = new ArrayList<>();
    static int answer = 0;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        for (int i = 0; i < N; i++) {
            tree.add(new ArrayList<>());
        }
        StringTokenizer st = new StringTokenizer(br.readLine());
        int root = 0;
        for (int i = 0; i < N; i++) {
            int parent = Integer.parseInt(st.nextToken());
            if(parent == -1){
                root = i;
                continue;
            }
            tree.get(parent).add(i);
        }
        int deleted = Integer.parseInt(br.readLine());
        if (root == deleted){
            System.out.println(0);
            return;
        }
        dfs(deleted, root);
        System.out.println(answer);
    }

    static void dfs(int deleted, int node) {
        if (tree.get(node).isEmpty()) {
            answer++;
            return;
        }
        for (int next : tree.get(node)) {
            if (next == deleted) continue;
            dfs(deleted, next);
        }
    }
}
