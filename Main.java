import java.util.*;

public class Main {

    static int minOps(List a) {
        int n = a.size();
        StringBuilder s = new StringBuilder(n);
        StringBuilder g = new StringBuilder(n);

        for (int i = 0; i < n; i++) s.append((char)((Integer)a.get(i)).intValue());
        for (int i = 0; i < n; i++) g.append((char)i);

        if (s.toString().equals(g.toString())) return 0;

        List mv = new ArrayList();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                int len = j - i;
                for (int k = 0; k <= n - len; k++) {
                    if (k == i) continue;
                    mv.add(new int[]{i, j, k});
                }
            }
        }

        Deque q1 = new ArrayDeque();
        Deque q2 = new ArrayDeque();
        Map d1 = new HashMap();
        Map d2 = new HashMap();

        String sStr = s.toString();
        String gStr = g.toString();

        q1.add(sStr); d1.put(sStr, new Integer(0));
        q2.add(gStr); d2.put(gStr, new Integer(0));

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

    static int expand(Deque q, Map dself, Map dother, List mv) {
        int m = q.size();
        while (m-- > 0) {
            String x = (String) q.pollFirst();
            int dx = ((Integer) dself.get(x)).intValue();

            for (int i = 0; i < mv.size(); i++) {
                int[] t = (int[]) mv.get(i);
                int a = t[0], b = t[1], c = t[2];
                int len = b - a;

                String bstr = x.substring(a, b);
                String r = x.substring(0, a) + x.substring(b);
                String y = r.substring(0, c) + bstr + r.substring(c);

                if (dself.containsKey(y)) continue;
                int nd = dx + 1;

                if (dother.containsKey(y))
                    return nd + ((Integer) dother.get(y)).intValue();

                dself.put(y, new Integer(nd));
                q.add(y);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        sc.nextLine();
        if (sc.hasNextLine()) sc.nextLine();

        List sh = new ArrayList();
        List og = new ArrayList();

        for (int i = 0; i < n; i++) sh.add(sc.nextLine());
        if (sc.hasNextLine()) sc.nextLine();
        for (int i = 0; i < n; i++) og.add(sc.nextLine());

        Map mp = new HashMap();
        for (int i = 0; i < n; i++) mp.put(og.get(i), new Integer(i));

        List a = new ArrayList();
        for (int i = 0; i < n; i++) a.add(mp.get(sh.get(i)));

        System.out.println(minOps(a));
    }
}
