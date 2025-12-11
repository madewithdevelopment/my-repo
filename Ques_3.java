import java.util.*;

public class Ques_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and cols: ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] A = new int[r][c];
        int[][] B = new int[r][c];

        System.out.println("Enter matrix A:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                A[i][j] = sc.nextInt();

        System.out.println("Enter matrix B:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                B[i][j] = sc.nextInt();

        System.out.println("Addition (A+B):");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++)
                System.out.print((A[i][j] + B[i][j]) + " ");
            System.out.println();
        }

        if (c != r) {
            System.out.println("For multiplication here, cols(A) must equal rows(B) (assume c == r).");
            sc.close();
            return;
        }

        int[][] C = new int[r][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < r; j++)
                for (int k = 0; k < c; k++)
                    C[i][j] += A[i][k] * B[k][j];

        System.out.println("Multiplication (A*B):");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++)
                System.out.print(C[i][j] + " ");
            System.out.println();
        }
        sc.close();
    }
}
