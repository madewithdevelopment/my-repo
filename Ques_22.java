import java.util.*;

public class Ques_22 {
    static class TNode {
        int data;
        TNode left, right;
        TNode(int d) { data = d; }
    }

    static void inorder(TNode root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    static void preorder(TNode root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    static void postorder(TNode root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    static TNode insertLevelOrder(int[] arr, int i) {
        if (i >= arr.length || arr[i] == -1) return null;
        TNode root = new TNode(arr[i]);
        root.left = insertLevelOrder(arr, 2 * i + 1);
        root.right = insertLevelOrder(arr, 2 * i + 2);
        return root;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of nodes (use -1 for null): ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter nodes level-order:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        TNode root = insertLevelOrder(arr, 0);
        System.out.print("Inorder: ");
        inorder(root); System.out.println();
        System.out.print("Preorder: ");
        preorder(root); System.out.println();
        System.out.print("Postorder: ");
        postorder(root); System.out.println();
        sc.close();
    }
}

