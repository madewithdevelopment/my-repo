import java.util.*;

public class Ques_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and cols: ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[r][c];
        System.out.println("Enter matrix:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                mat[i][j] = sc.nextInt();

        System.out.print("Enter key to search: ");
        int key = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                if (mat[i][j] == key) {
                    System.out.println("Found at (" + i + "," + j + ")");
                    found = true;
                }
        if (!found) System.out.println("Not found");
        sc.close();
    }
}
