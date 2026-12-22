import java.util.Scanner;

public class Composit_permutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcases = sc.nextInt();
        for (int i = 0; i < testcases; i++) {
            int n = sc.nextInt();
            if (n < 4) {
                System.out.print(-1);
            } else {
                for (int j = 1; j <= n; j++) {
                    if (j == 1) {
                        System.out.print(4 + " ");
                    } else if (j == 4) {
                        System.out.print(1 + " ");
                    } else {
                        System.out.print(j + " ");
                    }
                }

            }
            System.out.println();
        }
        sc.close();
    }
}
