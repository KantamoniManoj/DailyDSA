public class Recursion {
    static long start = System.currentTimeMillis();

    public static int fib(int n) {
        if (n == 1 || n == 0) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        int n = 6;
        System.out.print(fib(n));
        System.out.println("Time taken: " + (System.currentTimeMillis() - start) + "ms");

    }
}
// lets write DP Code LEtssssssssssss gooooooooooooo
// import java.util.Scanner;

// public class Recursion {
// static long start = System.currentTimeMillis();

// // Paste your code here

// public static int fib(int n, int[] f) {
// if (n == 0 || n == 1) {
// return n;
// }
// if (f[n] != 0) {
// return f[n];
// }
// f[n] = fib(n - 1, f) + fib(n - 2, f);
// return f[n];
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// int n = sc.nextInt();
// int[] f = new int[n + 1];
// System.out.println(fib(n, f));
// System.out.println("Time taken: " + (System.currentTimeMillis() - start) + "
// ms");

// }
// }