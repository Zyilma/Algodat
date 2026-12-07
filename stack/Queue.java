// Queue (FIFO) memakai circular array.
// Dengan operator %, posisi kosong di depan bisa dipakai lagi.
public class Queue {
    private int[] data;
    private int front = 0;    // indeks elemen paling depan
    private int rear = -1;    // indeks elemen paling belakang
    private int count = 0;    // jumlah elemen sekarang

    public Queue(int capacity) {
        data = new int[capacity];
    }

    public void enqueue(int x) {
        if (isFull()) {
            System.out.println("Queue penuh! Tidak bisa enqueue " + x);
            return;
        }
        rear = (rear + 1) % data.length;
        data[rear] = x;
        count++;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong! Tidak bisa dequeue");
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

    // cetak isi queue dari depan ke belakang
    public void print() {
        System.out.print("Queue (depan -> belakang): ");
        if (isEmpty()) {
            System.out.println("kosong");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.print(data[(front + i) % data.length] + " ");
        }
        System.out.println("(" + count + "/" + data.length + ")");
    }
}
