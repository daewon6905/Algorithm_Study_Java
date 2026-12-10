package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class N과M9 {
    static Set<String> set = new LinkedHashSet<>();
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

        for (String s : set) {
            System.out.println(s);
        }
    }

    static void backtrack(List<Integer> tmp, boolean[]visited) {
        if (tmp.size() == M) {
            StringBuilder sb = new StringBuilder();
            for (int num : tmp) {
                sb.append(num).append(" ");
            }
            set.add(sb.toString());
            return;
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
