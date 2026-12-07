// Queue (FIFO) using a circular array.
// With the modulo operator, the empty front slot can be used again.
public class Queue {
    private int[] data;
    private int front = 0;  // index of the frontmost element
    private int rear = -1;  // index of the rearmost element
    private int count = 0;  // number of elements now

    public Queue(int capacity) {
        data = new int[capacity];
    }

    public void enqueue(int x) {
        if (isFull()) {
            System.out.println("Queue full! Can't enqueue " + x);
            return;
        }
        rear = (rear + 1) % data.length;
        data[rear] = x;
        count++;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue empty! Can't dequeue");
            return 0;
        }
        int x = data[front];
        front = (front + 1) % data.length;
        count--;
        return x;
    }

    public int peek() {
        if (isEmpty()) return 0;
        return data[front];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == data.length;
    }

    public int size() {
        return count;
    }

    // Print the contents of the queue from front to back
    public void print() {
        System.out.print("Queue (front -> back): ");
        if (isEmpty()) {
            System.out.println("empty");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.print(data[(front + i) % data.length] + " ");
        }
        System.out.println("(" + count + "/" + data.length + ")");
    }
}
