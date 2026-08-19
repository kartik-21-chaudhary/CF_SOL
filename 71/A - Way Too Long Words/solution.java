import java.io.*;
import java.util.*;
 
public class Main {
 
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
}
 
public static void main(String[] args) throws Exception {
 
    FastScanner fs = new FastScanner(System.in);
    PrintWriter out = new PrintWriter(System.out);
 
    int n = fs.nextInt();
 
    for (int i = 0; i < n; i++) {
 
        String word = fs.next();
 
        if (word.length() > 10) {
 
            out.println(
            word.charAt(0) +
            "" +
            (word.length() - 2) +
            word.charAt(word.length() - 1)
        );
 
    } else {
 
    out.println(word);
}
}
 
out.flush();
}
}