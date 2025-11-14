// Seive Of Eratosthenes

import java.io.*;
import java.util.*;

public class Sieve {
    public static ArrayList<Integer> sieve(int N) {
        boolean[] isComposite = new boolean[N+1]; // default false
        ArrayList<Integer> primes = new ArrayList<>();
        if (N < 2) return primes;
        int limit = (int)Math.sqrt(N);
        for (int i = 2; i <= limit; i++) {
            if (!isComposite[i]) {
                for (int j = i * i; j <= N; j += i) isComposite[j] = true;
            }
        }
        for (int i = 2; i <= N; i++) if (!isComposite[i]) primes.add(i);
        return primes;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine().trim());
        ArrayList<Integer> primes = sieve(N);
        for (int p : primes) System.out.print(p + " ");
        System.out.println();
    }
}
