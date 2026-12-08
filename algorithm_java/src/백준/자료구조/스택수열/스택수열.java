package 백준.자료구조.스택수열;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class 스택수열 {
    static StringBuilder sb = new StringBuilder();

     public static void main(String[] args) throws IOException {
         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
         int n = Integer.parseInt(br.readLine());
         int cur = 1;
         Deque<Integer> stack = new ArrayDeque<>();
         for (int i = 0; i < n; i++) {
             int target = Integer.parseInt(br.readLine());
             while (cur <= target) {
                 pushCommand(stack, cur++);
             }
             if (stack.isEmpty() || stack.peek() != target) {
                 System.out.println("NO");
                 return;
             }
             popCommand(stack);
         }
         System.out.println(sb);
     }

    static void pushCommand(Deque<Integer>stack, int num) {
         stack.push(num);
         sb.append("+").append("\n");
    }

    static void popCommand(Deque<Integer> stack) {
         stack.pop();
         sb.append("-").append("\n");
    }
}
