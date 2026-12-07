// Program utama: demo Stack (kurung, infix -> postfix, hitung) dan Queue
public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1. STACK: INFIX PROCESSOR ===");
        String[] soal = {
            "(3 + 4) * 2",
            "3 + 4 * 2",
            "10 + 2 * (6 - 4) / 2",
            "100 / (5 + 5) - 3",
            "((2 + 3) * 4",
            "(5 + 3]"
        };

        for (int i = 0; i < soal.length; i++) {
            System.out.println("Infix   : " + soal[i]);

            if (!ParenthesisChecker.check(soal[i])) {
                System.out.println("Kurung  : TIDAK seimbang");
                System.out.println();
                continue;
            }
            System.out.println("Kurung  : seimbang");

            String postfix = InfixToPostfix.convert(soal[i]);
            System.out.println("Postfix : " + postfix);
            System.out.println("Hasil   : " + PostfixEvaluator.evaluate(postfix));
            System.out.println();
        }

        System.out.println("=== 2. QUEUE (circular, kapasitas 5) ===");
        Queue q = new Queue(5);

        System.out.println("[A] Enqueue 100, 200, 300, 400, 500");
        q.enqueue(100);
        q.enqueue(200);
        q.enqueue(300);
        q.enqueue(400);
        q.enqueue(500);
        q.print();

        System.out.println("[B] Peek = " + q.peek() + ", size = " + q.size() + ", penuh? " + q.isFull());

        System.out.println("[C] Enqueue 600 saat penuh:");
        q.enqueue(600);

        System.out.println("[D] Dequeue 2 kali: " + q.dequeue() + ", " + q.dequeue());
        q.print();

        System.out.println("[E] Enqueue 600 dan 700 (memakai slot depan yang kosong):");
        q.enqueue(600);
        q.enqueue(700);
        q.print();

        System.out.println("[F] Kosongkan queue:");
        while (!q.isEmpty()) {
            System.out.print(q.dequeue() + " ");
        }
        System.out.println();
        q.print();

        System.out.println("[G] Dequeue saat kosong:");
        q.dequeue();
    }
}
