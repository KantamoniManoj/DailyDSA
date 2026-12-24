import java.util.Scanner;

public class function {

    static int f(int num) {
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum += Math.pow(-1, i) * i;
        }
        return sum;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.print(f(num));
    }
}