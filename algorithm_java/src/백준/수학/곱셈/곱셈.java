package 백준.수학.곱셈;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class 곱셈 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long a = Integer.parseInt(st.nextToken());
        long e = Integer.parseInt(st.nextToken());
        long mod = Integer.parseInt(st.nextToken());

        System.out.println(power(a,e,mod));
    }

    static long power(long a, long e, long mod) {
        if (e == 1) {
            return a % mod;
        }
        long temp = power(a, e / 2, mod);

        if (e % 2 == 1) {
            return(temp*temp%mod) * a % mod;
        }
        return temp * temp % mod;
    }
}
