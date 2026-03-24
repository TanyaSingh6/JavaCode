package String;

import java.util.*;

public class ggg {

    static int N, K;
    static char[][][] cube = new char[6][][];
    static List<String> instructions;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        K = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < 6; i++) {
            cube[i] = new char[N][N];
            for (int j = 0; j < N; j++) {
                String[] parts = sc.nextLine().trim().split(" ");
                for (int k = 0; k < N; k++)
                    cube[i][j][k] = parts[k].charAt(0);
            }
        }

        // Read instructions
        instructions = new ArrayList<>();
        for (int i = 0; i < K; i++) {
            instructions.add(sc.nextLine().trim());
        }

        System.out.println("Not Possible");
    }

}

