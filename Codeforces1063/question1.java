package Codeforces1063;
import java.util.*;
import java.io.*;

public class question1 {
    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader();
        StringBuilder sb = new StringBuilder();
        int t = in.nextInt();  // number of test cases

        while (t-- > 0) {
            int n = in.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = in.nextInt();

            // Use a HashSet to check duplicates efficiently
            Set<Integer> seen = new HashSet<>();
            boolean hasDuplicate = false;
            for (int num : arr) {
                if (!seen.add(num)) {
                    hasDuplicate = true;
                    break;
                }
            }

            sb.append(hasDuplicate ? "YES\n" : "NO\n");
        }

        System.out.print(sb);
    }
    static class FastReader {
        private final BufferedReader br;
        private StringTokenizer st;
        FastReader() { br = new BufferedReader(new InputStreamReader(System.in)); }
        String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            return st.nextToken();
        }
        int nextInt() throws IOException { return Integer.parseInt(next()); }
    }
}
