package Arrays;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a Number :");
        int num = sc.nextInt();
        boolean is_prime = false;
        for (int i = 2; i < num / 2; i++) {
            if (num % i == 0) {
                System.out.print("Its not a Prime Number");
                is_prime = true;
                break;
            }
        }
        if (!is_prime) {
            System.out.print("It is a Prime");
        }

    }

}
