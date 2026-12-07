// Queue demo: basic operations and slot reuse (circular)
public class QueueDemo {
    public static void main(String[] args) {
        System.out.println("=== QUEUE (circular, capacity 5) ===");
        Queue q = new Queue(5);

        System.out.println("[A] Enqueue 100, 200, 300, 400, 500");
        q.enqueue(100);
        q.enqueue(200);
        q.enqueue(300);
        q.enqueue(400);
        q.enqueue(500);
        q.print();

        System.out.println("[B] Peek = " + q.peek() + ", size = " + q.size()
                + ", full? " + q.isFull());

        System.out.println("[C] Enqueue 600 when full:");
        q.enqueue(600);

        System.out.println("[D] Dequeue 2 times: " + q.dequeue() + ", " + q.dequeue());
        q.print();

        System.out.println("[E] Enqueue 600 and 700 (using the empty front slot):");
        q.enqueue(600);
        q.enqueue(700);
        q.print();

        System.out.println("[F] Empty the queue:");
        while (!q.isEmpty()) {
            System.out.print(q.dequeue() + " ");
        }
        System.out.println();
        q.print();

        System.out.println("[G] Dequeue when empty:");
        q.dequeue();
    }
}
