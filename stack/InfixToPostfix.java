// Mengubah infix menjadi postfix
// Contoh: 3 + 4 * 2  ->  3 4 2 * +
public class InfixToPostfix {

    // makin besar angkanya, makin tinggi prioritasnya
    private static int priority(char op) {
        if (op == '*' || op == '/' || op == '%') return 2;
        if (op == '+' || op == '-') return 1;
        return 0;   // untuk "("
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '%';
    }

    public static String convert(String infix) {
        Stack s = new Stack(infix.length());
        String result = "";

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if (c == ' ') {
                continue;
            } else if (Character.isDigit(c)) {
                // baca angka sampai habis (bisa lebih dari 1 digit)
                while (i < infix.length() && Character.isDigit(infix.charAt(i))) {
                    result += infix.charAt(i);
                    i++;
                }
                i--;
                result += " ";
            } else if (c == '(') {
                s.push(c);
            } else if (c == ')') {
                // pop sampai ketemu kurung buka
                while (!s.isEmpty() && s.peek() != '(') {
                    result += (char) s.pop() + " ";
                }
                s.pop();   // buang "("
            } else if (isOperator(c)) {
                // pop operator yang prioritasnya >= operator ini
                while (!s.isEmpty() && priority((char) s.peek()) >= priority(c)) {
                    result += (char) s.pop() + " ";
                }
                s.push(c);
            }
        }

        // keluarkan sisa operator
        while (!s.isEmpty()) {
            result += (char) s.pop() + " ";
        }
        return result.trim();
    }
}
