package String;
import java.util.*;

public class Hello {
    static int n, m;
    static char[][] grid;
    static boolean[][] cableVisited;
    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, 1, -1};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        sc.nextLine();
        grid = new char[n][m];
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            for (int j = 0; j < m; j++) {
                grid[i][j] = line.charAt(j);
            }
        }
        cableVisited = new boolean[n][m];
        int startX = -1, startY = -1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 'C' && isBoundary(i, j)) {
                    startX = i;
                    startY = j;
                    break;
                }
            }
            if (startX != -1) break;
        }
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{startX, startY});
        cableVisited[startX][startY] = true;
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int k = 0; k < 4; k++) {
                int nx = cur[0] + dx[k];
                int ny = cur[1] + dy[k];
                if (inBounds(nx, ny) && !cableVisited[nx][ny] && grid[nx][ny] == 'C') {
                    cableVisited[nx][ny] = true;
                    q.add(new int[]{nx, ny});
                }
            }
        }
        int switches = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (cableVisited[i][j] && grid[i][j] == 'R') {
                    // R means rod is above cable -> needs switch
                    switches++;
                }
            }
        }
        System.out.println(switches);
    }
    static boolean inBounds(int x, int y) {
        return x >= 0 && x < n && y >= 0 && y < m;
    }
    static boolean isBoundary(int x, int y) {
        return x == 0 || y == 0 || x == n - 1 || y == m - 1;
    }
}
