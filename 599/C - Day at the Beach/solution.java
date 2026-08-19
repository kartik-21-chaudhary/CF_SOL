import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = 1;
        // t = fs.nextInt();
 
        while (t-- > 0) {
 
            int n = fs.nextInt();
 
            int[] h = new int[n];
 
            for (int i = 0; i < n; i++) {
                h[i] = fs.nextInt();
            }
 
        int[] prefixMax = new int[n];
        int[] suffixMin = new int[n];
 
        // Find maximum from the left
        prefixMax[0] = h[0];
 
        for (int i = 1; i < n; i++) {
            prefixMax[i] = Math.max(prefixMax[i - 1], h[i]);
        }
 
    // Find minimum from the right
    suffixMin[n - 1] = h[n - 1];
 
    for (int i = n - 2; i >= 0; i--) {
        suffixMin[i] = Math.min(suffixMin[i + 1], h[i]);
    }
 
int blocks = 1;
 
// Check where we can split
for (int i = 0; i < n - 1; i++) {
 
    if (prefixMax[i] <= suffixMin[i + 1]) {
        blocks++;
    }
}
 
out.println(blocks);
}
 
out.flush();
}
 
static class FastScanner {
    private final BufferedReader br;
    private StringTokenizer st;
 
    FastScanner(InputStream in) {
        br = new BufferedReader(new InputStreamReader(in));
    }
 
String next() throws IOException {
    while (st == null || !st.hasMoreTokens()) {
        String line = br.readLine();
        if (line == null) return null;
        st = new StringTokenizer(line);
    }
return st.nextToken();
}
 
int nextInt() throws IOException {
    return Integer.parseInt(next());
}
 
long nextLong() throws IOException {
    return Long.parseLong(next());
}
}
}