package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class N과M12 {
    static StringBuilder sb = new StringBuilder();
    static Set<Integer> set = new TreeSet<>();
    static int N;
    static int M;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            int n = Integer.parseInt(st.nextToken());
            set.add(n);
        }
        int[] arr = set.stream().mapToInt(Integer::intValue)
                .toArray();
        backtrack(0, arr, new ArrayList<>());
        System.out.println(sb);
    }

    static void backtrack(int start, int[] arr, List<Integer> tmp) {
        if (tmp.size() == M) {
            for (int num : tmp) {
                sb.append(num).append(" ");
            }
            sb.append("\n");
            return;
        }
        for (int i = start; i < arr.length; i++) {
            tmp.add(arr[i]);
            backtrack(i, arr, tmp);
            tmp.remove(tmp.size() - 1);
        }
    }
}
