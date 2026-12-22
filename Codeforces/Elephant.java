import java.util.Scanner;

public class Elephant {
    static int steps = 0;

    public static int max_steps(int n) {

        if (n == 0) {
            return steps;
        }
        if (n >= 5) {
            n = n - 5;
            steps++;
        } else if (n >= 4) {
            n = n - 4;
            steps++;
        } else if (n >= 3) {
            n = n - 3;
            steps++;
        } else if (n >= 2) {
            n = n - 2;
            steps++;
        } else {
            n = n - 1;
            steps++;
        }
        return max_steps(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(max_steps(n));
    }
}
