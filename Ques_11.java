import java.util.*;

public class Ques_11 {
    static int[] firstLast(int[] arr, int x) {
        int n = arr.length;
        int first = -1, last = -1;
        int l = 0, r = n - 1;
        // first
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (arr[mid] >= x) {
                if (arr[mid] == x) first = mid;
                r = mid - 1;
            } else l = mid + 1;
        }
        // last
        l = 0; r = n - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (arr[mid] <= x) {
                if (arr[mid] == x) last = mid;
                l = mid + 1;
            } else r = mid - 1;
        }
        return new int[]{first, last};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter sorted elements (with duplicates):");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter x: ");
        int x = sc.nextInt();
        int[] p = firstLast(arr, x);
        System.out.println("First: " + p[0] + ", Last: " + p[1]);
        sc.close();
    }
}
