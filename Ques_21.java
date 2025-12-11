import java.util.*;

public class Ques_21 {
    static class CircularQueue {
        int front, rear, size, cap;
        int[] arr;
        CircularQueue(int c) {
            cap = c; size = 0;
            front = 0; rear = c - 1;
            arr = new int[cap];
        }
        boolean isEmpty() { return size == 0; }
        boolean isFull() { return size == cap; }
        void push(int x) {
            if (isFull()) {
                System.out.println("Queue full");
                return;
            }
            rear = (rear + 1) % cap;
            arr[rear] = x;
            size++;
        }
        int pop() {
            if (isEmpty()) {
                System.out.println("Queue empty");
                return -1;
            }
            int x = arr[front];
            front = (front + 1) % cap;
            size--;
            return x;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter capacity: ");
        int n = sc.nextInt();
        CircularQueue q = new CircularQueue(n);
        int choice;
        do {
            System.out.println("\nQueue Menu: 1.Push 2.Pop 3.isEmpty 4.isFull 5.Exit");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Value: ");
                int x = sc.nextInt();
                q.push(x);
            } else if (choice == 2) {
                System.out.println("Popped: " + q.pop());
            } else if (choice == 3) {
                System.out.println(q.isEmpty() ? "Empty" : "Not empty");
            } else if (choice == 4) {
                System.out.println(q.isFull() ? "Full" : "Not full");
            }
        } while (choice != 5);
        sc.close();
    }
}
