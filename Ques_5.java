import java.util.*;

public class Ques_5 {
    static long factIter(int n) {
        long res = 1;
        for (int i = 2; i <= n; i++) res *= i;
        return res;
    }

    static long factRec(int n) {
        if (n <= 1) return 1;
        return n * factRec(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Iterative factorial: " + factIter(n));
        System.out.println("Recursive factorial: " + factRec(n));
        sc.close();
    }
}
