import java.util.*;

public class Ques_23 {
    static class TNode {
        int data;
        TNode left, right;
        TNode(int d) { data = d; }
    }

    static TNode bstInsert(TNode root, int key) {
        if (root == null) return new TNode(key);
        if (key < root.data) root.left = bstInsert(root.left, key);
        else if (key > root.data) root.right = bstInsert(root.right, key);
        return root;
    }

    static TNode bstSearch(TNode root, int key) {
        if (root == null || root.data == key) return root;
        if (key < root.data) return bstSearch(root.left, key);
        return bstSearch(root.right, key);
    }

    static TNode minValueNode(TNode node) {
        TNode current = node;
        while (current != null && current.left != null) current = current.left;
        return current;
    }

    static TNode bstDelete(TNode root, int key) {
        if (root == null) return root;
        if (key < root.data) root.left = bstDelete(root.left, key);
        else if (key > root.data) root.right = bstDelete(root.right, key);
        else {
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            TNode temp = minValueNode(root.right);
            root.data = temp.data;
            root.right = bstDelete(root.right, temp.data);
        }
        return root;
    }

    static void inorder(TNode root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TNode root = null;
        int choice;
        do {
            System.out.println("\nBST Menu: 1.Insert 2.Delete 3.Search 4.Inorder 5.Exit");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Value: ");
                int x = sc.nextInt();
                root = bstInsert(root, x);
            } else if (choice == 2) {
                System.out.print("Value: ");
                int x = sc.nextInt();
                root = bstDelete(root, x);
            } else if (choice == 3) {
                System.out.print("Value: ");
                int x = sc.nextInt();
                TNode res = bstSearch(root, x);
                System.out.println(res != null ? "Found" : "Not found");
            } else if (choice == 4) {
                inorder(root); System.out.println();
            }
        } while (choice != 5);
        sc.close();
    }
}
