import java.util.*;

class Slide {
    int x1, y1, x2, y2;
    public Slide(int a, int b, int c, int d) {
        x1 = a; y1 = b; x2 = c; y2 = d;
    }
}
public class Solutionc
{
    static List<Slide> slides = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            slides.add(new Slide(sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt()));
        }

        int x = sc.nextInt();
        int y = sc.nextInt();
        int energy = sc.nextInt();

        while (energy > 0 && x > 0) {
            Slide slide = findSlideAt(x, y);

            if (slide != null) {
                // Move along the slide
                int[] nxt = slideDirection(slide, x, y);
                if (nxt[0] == x && nxt[1] == y) { // stuck at slide
                    int cost = x * y;
                    if (energy >= cost) energy -= cost; // use energy to unlock
                    else break;
                } else {
                    x = nxt[0];
                    y = nxt[1];
                    energy--;
                }
            } else {
                x--;
            }
        }
        System.out.println(x + " " + y);
    }
    static Slide findSlideAt(int x, int y) {
        for (Slide s : slides) {
            if (isOnSlide(s, x, y)) return s;
        }
        return null;
    }
    static boolean isOnSlide(Slide s, int x, int y) {
        int dx = s.x2 - s.x1;
        int dy = s.y2 - s.y1;
        if (Math.abs(dx) != Math.abs(dy)) return false;  // Not a valid diagonal line
        if ((x - s.x1) * (s.y2 - s.y1) != (y - s.y1) * (s.x2 - s.x1)) return false;

        return between(x, s.x1, s.x2) && between(y, s.y1, s.y2);
    }
    static boolean between(int v, int a, int b) {
        return v >= Math.min(a, b) && v <= Math.max(a, b);
    }
    static int[] slideDirection(Slide s, int x, int y) {
        if (s.x2 > s.x1 && s.y2 < s.y1) {
            return new int[]{x + 1, y - 1};
        } else if (s.x2 < s.x1 && s.y2 < s.y1) {
            return new int[]{x - 1, y - 1};
        } else {
            return new int[]{x, y};
        }
    }
}
