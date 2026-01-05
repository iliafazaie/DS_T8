import java.io.*;
import java.util.*;

public class Main {
    static int n, m;
    static List<Integer>[] tree;
    static List<int[]> extraEdges = new ArrayList<>();
    static int[] tin, tout, depth, parent;
    static int timer = 0;

    static void dfs(int u, int p) {
        parent[u] = p;
        tin[u] = ++timer;
        for (int v : tree[u]) {
            if (v == p) continue;
            depth[v] = depth[u] + 1;
            dfs(v, u);
        }
        tout[u] = timer;
    }

    static boolean isAncestor(int u, int v) {
        return tin[u] <= tin[v] && tout[v] <= tout[u];
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        n = fs.nextInt();
        m = fs.nextInt();

        tree = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) tree[i] = new ArrayList<>();

        // n-1 tree edges
        for (int i = 0; i < n - 1; i++) {
            int u = fs.nextInt();
            int v = fs.nextInt();
            tree[u].add(v);
            tree[v].add(u);
        }

        // extra edges
        for (int i = n - 1; i < m; i++) {
            int u = fs.nextInt();
            int v = fs.nextInt();
            extraEdges.add(new int[]{u, v});
        }

        tin = new int[n + 1];
        tout = new int[n + 1];
        depth = new int[n + 1];
        parent = new int[n + 1];

        List<Integer> answer = new ArrayList<>();

        for (int root = 1; root <= n; root++) {
            timer = 0;
            dfs(root, 0);

            boolean ok = true;
            for (int[] e : extraEdges) {
                int u = e[0], v = e[1];
                if (!isAncestor(u, v) && !isAncestor(v, u)) {
                    ok = false;
                    break;
                }
            }

            if (ok) answer.add(root);
        }

        if (answer.isEmpty()) {
            System.out.println(-1);
        } else {
            StringBuilder sb = new StringBuilder();
            for (int x : answer) sb.append(x).append(" ");
            System.out.println(sb.toString().trim());
        }
    }

    // Fast I/O
    static class FastScanner {
        byte[] buf = new byte[1 << 16];
        int idx = 0, size = 0;
        InputStream in;

        FastScanner(InputStream in) {
            this.in = in;
        }

        int read() throws IOException {
            if (idx >= size) {
                size = in.read(buf);
                idx = 0;
                if (size <= 0) return -1;
            }
            return buf[idx++];
        }

        int nextInt() throws IOException {
            int c, sign = 1, val = 0;
            do {
                c = read();
            } while (c <= ' ');
            if (c == '-') {
                sign = -1;
                c = read();
            }
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }
            return val * sign;
        }
    }
}
