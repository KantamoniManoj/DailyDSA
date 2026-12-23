// import java.util.Scanner;

// public class Divisibility_problem {

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int test_cases = sc.nextInt();
//         while (test_cases-- > 0) {
//             int a = sc.nextInt();
//             int b = sc.nextInt();
//             int count = 0;
//             while (a % b != 0) {
//                 count++;
//                 a++;
//             }
//             System.out.print(count);
//             System.out.println();
//         }
//     }
// }
//got TLE err for this code 

import java.util.Scanner;

public class Divisibility_problem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int testCases = sc.nextInt();

        while (testCases-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            int moves = (b - (a % b)) % b;

            System.out.println(moves);
        }

        sc.close();
    }
}
