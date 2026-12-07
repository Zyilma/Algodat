// Menghitung hasil ekspresi postfix
// Contoh: "3 4 2 * +"  ->  11
public class PostfixEvaluator {

    public static int evaluate(String postfix) {
        Stack s = new Stack(postfix.length());

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);

            if (c == ' ') {
                continue;
            } else if (Character.isDigit(c)) {
                // baca angka sampai habis, lalu push
                int num = 0;
                while (i < postfix.length() && Character.isDigit(postfix.charAt(i))) {
                    num = num * 10 + (postfix.charAt(i) - '0');
                    i++;
                }
                i--;
                s.push(num);
            } else {
                // operator -> ambil 2 angka, hitung, push hasilnya
                int b = s.pop();   // angka kanan
                int a = s.pop();   // angka kiri
                if (c == '+') s.push(a + b);
                else if (c == '-') s.push(a - b);
                else if (c == '*') s.push(a * b);
                else if (c == '/') s.push(a / b);
                else if (c == '%') s.push(a % b);
            }
        }
        return s.pop();
    }
}
