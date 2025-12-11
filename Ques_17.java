import java.util.*;

public class Ques_17 {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static Node insertStart(Node head, int val) {
        Node n = new Node(val);
        n.next = head;
        return n;
    }

    static Node insertEnd(Node head, int val) {
        Node n = new Node(val);
        if (head == null) return n;
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = n;
        return head;
    }

    static Node insertAtPos(Node head, int pos, int val) {
        if (pos == 0) return insertStart(head, val);
        Node temp = head;
        for (int i = 0; temp != null && i < pos - 1; i++) temp = temp.next;
        if (temp == null) {
            System.out.println("Invalid position");
            return head;
        }
        Node n = new Node(val);
        n.next = temp.next;
        temp.next = n;
        return head;
    }

    static Node deleteStart(Node head) {
        if (head == null) return null;
        return head.next;
    }

    static Node deleteEnd(Node head) {
        if (head == null) return null;
        if (head.next == null) return null;
        Node temp = head;
        while (temp.next.next != null) temp = temp.next;
        temp.next = null;
        return head;
    }

    static Node deleteAtPos(Node head, int pos) {
        if (pos == 0) return deleteStart(head);
        Node temp = head;
        for (int i = 0; temp != null && i < pos - 1; i++) temp = temp.next;
        if (temp == null || temp.next == null) {
            System.out.println("Invalid position");
            return head;
        }
        temp.next = temp.next.next;
        return head;
    }

    static Node searchNode(Node head, int key) {
        while (head != null) {
            if (head.data == key) return head;
            head = head.next;
        }
        return null;
    }

    static void displayList(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null;
        int choice;
        do {
            System.out.println("\nSingly Linked List Menu:");
            System.out.println("1.Insert start 2.Insert end 3.Insert at pos");
            System.out.println("4.Delete start 5.Delete end 6.Delete at pos");
            System.out.println("7.Search 8.Display 9.Exit");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Value: ");
                int val = sc.nextInt();
                head = insertStart(head, val);
            } else if (choice == 2) {
                System.out.print("Value: ");
                int val = sc.nextInt();
                head = insertEnd(head, val);
            } else if (choice == 3) {
                System.out.print("Pos and value: ");
                int pos = sc.nextInt();
                int val = sc.nextInt();
                head = insertAtPos(head, pos, val);
            } else if (choice == 4) {
                head = deleteStart(head);
            } else if (choice == 5) {
                head = deleteEnd(head);
            } else if (choice == 6) {
                System.out.print("Pos: ");
                int pos = sc.nextInt();
                head = deleteAtPos(head, pos);
            } else if (choice == 7) {
                System.out.print("Key: ");
                int key = sc.nextInt();
                Node res = searchNode(head, key);
                System.out.println(res != null ? "Found" : "Not found");
            } else if (choice == 8) {
                displayList(head);
            }
        } while (choice != 9);
        sc.close();
    }
}

