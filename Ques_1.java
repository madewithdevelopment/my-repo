import java.util.*;

public class Ques_1 {
    static void insertElement(ArrayList<Integer> arr, int pos, int val) {
        if (pos < 0 || pos > arr.size()) {
            System.out.println("Invalid position");
            return;
        }
        arr.add(pos, val);
    }

    static void deleteElement(ArrayList<Integer> arr, int pos) {
        if (pos < 0 || pos >= arr.size()) {
            System.out.println("Invalid position");
            return;
        }
        arr.remove(pos);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        ArrayList<Integer> arr = new ArrayList<>();
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr.add(sc.nextInt());

        System.out.print("1. Insert  2. Delete : ");
        int choice = sc.nextInt();
        if (choice == 1) {
            System.out.print("Position (0-based) and value: ");
            int pos = sc.nextInt();
            int val = sc.nextInt();
            insertElement(arr, pos, val);
        } else if (choice == 2) {
            System.out.print("Position (0-based) to delete: ");
            int pos = sc.nextInt();
            deleteElement(arr, pos);
        }

        System.out.print("Array: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
        sc.close();
    }
}
