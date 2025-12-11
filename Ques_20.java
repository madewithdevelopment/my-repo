import java.util.*;

public class Ques_20 {
    static class StackArr {
        int top, cap;
        int[] arr;
        StackArr(int c) {
            cap = c; top = -1;
            arr = new int[cap];
        }
        boolean isEmpty() { return top == -1; }
        boolean isFull() { return top == cap - 1; }
        void push(int x) {
            if (isFull()) {
                System.out.println("Stack overflow");
                return;
            }
            arr[++top] = x;
        }
        int pop() {
            if (isEmpty()) {
                System.out.println("Stack underflow");
                return -1;
            }
            return arr[top--];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter stack capacity: ");
        int n = sc.nextInt();
        StackArr st = new StackArr(n);
        int choice;
        do {
            System.out.println("\nStack Menu: 1.Push 2.Pop 3.isEmpty 4.isFull 5.Exit");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Value: ");
                int x = sc.nextInt();
                st.push(x);
            } else if (choice == 2) {
                System.out.println("Popped: " + st.pop());
            } else if (choice == 3) {
                System.out.println(st.isEmpty() ? "Empty" : "Not empty");
            } else if (choice == 4) {
                System.out.println(st.isFull() ? "Full" : "Not full");
            }
        } while (choice != 5);
        sc.close();
    }
}
