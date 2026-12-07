// Stack (LIFO) memakai array.
// Isinya int. Operator (+ - * /) disimpan sebagai kode karakternya,
// jadi satu stack bisa dipakai untuk angka maupun operator.
public class Stack {
    private int[] data;
    private int top = -1;   // indeks elemen paling atas

    public Stack(int capacity) {
        data = new int[capacity];
    }

    public void push(int x) {
        if (isFull()) {
            System.out.println("Stack penuh!");
            return;
        }
        top++;
        data[top] = x;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack kosong!");
            return 0;
        }
        int x = data[top];
        top--;
        return x;
    }

    public int peek() {
        if (isEmpty()) return 0;
        return data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == data.length - 1;
    }
}
