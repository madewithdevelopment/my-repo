import java.util.*;

public class Ques_19 {
    static class CNode {
        int data;
        CNode next;
        CNode(int d) { data = d; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        CNode head = null, tail = null;
        System.out.println("Enter data:");
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            CNode node = new CNode(x);
            if (head == null) {
                head = tail = node;
                node.next = head;
            } else {
                tail.next = node;
                tail = node;
                tail.next = head;
            }
        }
        if (head == null) {
            sc.close();
            return;
        }
        System.out.print("Circular list: ");
        CNode temp = head;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);
        System.out.println();
        sc.close();
    }
}
