import java.util.*;

public class Ques_6 {
    static void fibIter(int n) {
        long a = 0, b = 1;
        System.out.print("Fibonacci (iterative): ");
        if (n >= 1) System.out.print(a + " ");
        if (n >= 2) System.out.print(b + " ");
        for (int i = 3; i <= n; i++) {
            long c = a + b;
            System.out.print(c + " ");
            a = b; b = c;
        }
        System.out.println();
    }

    static long fibRec(int n) {
        if (n <= 1) return n;
        return fibRec(n - 1) + fibRec(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter count n: ");
        int n = sc.nextInt();
        fibIter(n);
        System.out.print("Fibonacci (recursive): ");
        for (int i = 0; i < n; i++) System.out.print(fibRec(i) + " ");
        System.out.println();
        sc.close();
    }
}
