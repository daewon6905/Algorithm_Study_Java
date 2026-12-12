package 백준.그래프.트리;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;


public class 트리순회 {
    static char[][] tree = new char[26][2];
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int parent = st.nextToken().charAt(0) - 'A';
            tree[parent][0] = st.nextToken().charAt(0);
            tree[parent][1] = st.nextToken().charAt(0);
        }

        pre_order('A');
        System.out.println();
        in_order('A');
        System.out.println();
        post_order('A');

    }

    static void pre_order(char c) {
        if (c == '.') return;
        System.out.print(c);
        pre_order(tree[c-'A'][0]);
        pre_order(tree[c-'A'][1]);
    }

    static void in_order(char c) {
        if (c == '.') return;
        pre_order(tree[c-'A'][0]);
        System.out.print(c);
        pre_order(tree[c-'A'][1]);
    }

    static void post_order(char c) {
        if (c == '.') return;
        pre_order(tree[c-'A'][0]);
        pre_order(tree[c-'A'][1]);
        System.out.print(c);
    }
}
