import java.util.*;

public class Slutiond {

    static int minOps(List<Integer> a) {
        int n = a.size();
        StringBuilder s = new StringBuilder(n);
        StringBuilder g = new StringBuilder(n);

        for (int i = 0; i < n; i++) s.append((char)(int)a.get(i));
        for (int i = 0; i < n; i++) g.append((char)i);

        if (s.toString().equals(g.toString())) return 0;

        List<int[]> mv = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                int len = j - i;
                for (int k = 0; k <= n - len; k++) {
                    if (k == i) continue;
                    mv.add(new int[]{i, j, k});
                }
            }
        }

        Deque<String> q1 = new ArrayDeque<>();
        Deque<String> q2 = new ArrayDeque<>();
        Map<String, Integer> d1 = new HashMap<>();
        Map<String, Integer> d2 = new HashMap<>();

        String sStr = s.toString();
        String gStr = g.toString();

        q1.add(sStr); d1.put(sStr, 0);
        q2.add(gStr); d2.put(gStr, 0);

        while (!q1.isEmpty() && !q2.isEmpty()) {
            int ans;
            if (q1.size() <= q2.size()) {
                ans = expand(q1, d1, d2, mv);
            } else {
                ans = expand(q2, d2, d1, mv);
            }
            if (ans != -1) return ans;
        }

        return 0;
    }

    static int expand(Deque<String> q, Map<String, Integer> dself,
                      Map<String, Integer> dother, List<int[]> mv) {

        int m = q.size();
        while (m-- > 0) {
            String x = q.pollFirst();
            int dx = dself.get(x);

            for (int[] t : mv) {
                int i = t[0], j = t[1], k = t[2];
                int len = j - i;
                String b = x.substring(i, j);
                String r = x.substring(0, i) + x.substring(j);
                String y = r.substring(0, k) + b + r.substring(k);

                if (dself.containsKey(y)) continue;
                int nd = dx + 1;

                if (dother.containsKey(y)) return nd + dother.get(y);
                dself.put(y, nd);
                q.add(y);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        sc.nextLine(); // consume endline
        if (sc.hasNextLine()) sc.nextLine(); // blank line

        List<String> sh = new ArrayList<>();
        List<String> og = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            sh.add(sc.nextLine());
        }

        if (sc.hasNextLine()) sc.nextLine(); // blank line

        for (int i = 0; i < n; i++) {
            og.add(sc.nextLine());
        }

        Map<String, Integer> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            mp.put(og.get(i), i);
        }

        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(mp.get(sh.get(i)));
        }

        System.out.println(minOps(a));
    }
}
