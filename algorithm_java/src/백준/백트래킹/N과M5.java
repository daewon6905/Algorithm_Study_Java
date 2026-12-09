package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class N과M5 {
    static StringBuilder sb = new StringBuilder();
    static List<Integer> list = new ArrayList<>();
    static int N;
    static int M;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            list.add(Integer.parseInt(st.nextToken()));
        }
        Collections.sort(list);
        boolean[] visited = new boolean[N];
        backtrack(new ArrayList<>(), visited);
        System.out.println(sb);
    }

    static void backtrack(List<Integer> tmp, boolean[]visited) {
        if (tmp.size() == M) {
            for (int num : tmp) {
                sb.append(num).append(" ");
            }
            sb.append("\n");
        }
        for (int i = 0; i < N; i++) {
            if (!visited[i]) {
                visited[i] = true;
                tmp.add(list.get(i));
                backtrack(tmp, visited);
                tmp.removeLast();
                visited[i] = false;
            }
        }
    }
}
