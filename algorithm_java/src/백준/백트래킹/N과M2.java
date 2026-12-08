package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class N과M2 {
    static List<List<Integer>> comb = new ArrayList<>();
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        backtrack(1, N, M, new ArrayList<>());
        System.out.println(sb);
    }

    static void backtrack(int start, int n, int m, List<Integer> tmp) {
        if (tmp.size() == m) {
            for (int num : tmp) {
                sb.append(num).append(" ");
            }
            sb.append("\n");
            return;
        }
        for (int i = start; i <= n; i++) {
            tmp.add(i);
            backtrack(i + 1, n, m, tmp);
            tmp.remove(tmp.size() - 1);
        }
    }
}
