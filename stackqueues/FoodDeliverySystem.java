package stackqueues;
import java.util.Scanner;


class Stack {
    int[] arr;
    int top;
    int capacity;

    Stack(int size) {
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    void push(int x) {
        if (isFull()) return;
        arr[++top] = x;
    }

    int pop() {
        if (isEmpty()) return -1;
        return arr[top--];
    }

    int peek() {
        if (isEmpty()) return -1;
        return arr[top];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == capacity - 1;
    }
}

// Custom Queue Implementation for Order Processing (FIFO)
class Queue {
    int[] arr;
    int front, rear, capacity;

    Queue(int size) {
        arr = new int[size];
        capacity = size;
        front = 0;
        rear = -1;
    }

    void enqueue(int x) {
        if (isFull()) return;
        arr[++rear] = x;
    }

    int dequeue() {
        if (isEmpty()) return -1;
        int item = arr[front];
        for (int i = 0; i < rear; i++) {
            arr[i] = arr[i + 1];
        }
        rear--;
        return item;
    }

    boolean isEmpty() {
        return rear < front;
    }

    boolean isFull() {
        return rear == capacity - 1;
    }

    void display() {
        if (isEmpty()) {
            System.out.print("Empty");
            return;
        }
        for (int i = 0; i <= rear; i++) {
            System.out.print(arr[i] + (i == rear ? "" : ", "));
        }
    }

    // Helper to check if an ID exists and remove it (Core Logic Challenge)
    boolean removeOrder(int id) {
        boolean found = false;
        Queue temp = new Queue(capacity);
        while (!this.isEmpty()) {
            int current = this.dequeue();
            if (current == id) {
                found = true;
            } else {
                temp.enqueue(current);
            }
        }
        while (!temp.isEmpty()) {
            this.enqueue(temp.dequeue());
        }
        return found;
    }
}

public class FoodDeliverySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue orderQueue = new Queue(10);
        Queue kitchenQueue = new Queue(10);
        Stack cancelStack = new Stack(10);

        while (sc.hasNext()) {
            String command = sc.next();

            if (command.equalsIgnoreCase("ORDER")) {
                int id = sc.nextInt();
                orderQueue.enqueue(id);
                cancelStack.push(id);
                System.out.println("Order " + id + " Placed");

            } else if (command.equalsIgnoreCase("CANCEL")) {
                if (cancelStack.isEmpty()) {
                    System.out.println("No orders to cancel");
                } else {
                    int idToCancel = cancelStack.pop();
                    boolean removed = orderQueue.removeOrder(idToCancel);
                    if (!removed) {
                        System.out.println("Cannot cancel processed order");
                    } else {
                        System.out.println("Order " + idToCancel + " Cancelled");
                    }
                }

            } else if (command.equalsIgnoreCase("PROCESS")) {
                if (orderQueue.isEmpty()) {
                    System.out.println("No orders to process");
                } else {
                    int id = orderQueue.dequeue();
                    kitchenQueue.enqueue(id);
                    System.out.println("Processing Order " + id);
                }

            } else if (command.equalsIgnoreCase("COMPLETE")) {
                if (kitchenQueue.isEmpty()) {
                    System.out.println("No orders in kitchen");
                } else {
                    int id = kitchenQueue.dequeue();
                    System.out.println("Order " + id + " Completed");
                }

            } else if (command.equalsIgnoreCase("DISPLAY")) {
                System.out.print("Pending Orders: ");
                orderQueue.display();
                System.out.println();
                System.out.print("Kitchen Orders: ");
                kitchenQueue.display();
                System.out.println();
            }
        }
        sc.close();
    }
}