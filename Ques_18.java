import java.util.*;

public class Ques_18 {
    static class DNode {
        int data;
        DNode prev, next;
        DNode(int d) { data = d; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        DNode head = null, tail = null;
        System.out.println("Enter data:");
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            DNode node = new DNode(x);
            if (head == null) head = tail = node;
            else {
                tail.next = node;
                node.prev = tail;
                tail = node;
            }
        }
        System.out.print("Doubly list forward: ");
        DNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
        sc.close();
    }
}
