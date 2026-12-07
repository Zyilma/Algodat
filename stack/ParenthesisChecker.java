// Cek apakah kurung ( ) [ ] { } seimbang
public class ParenthesisChecker {

    public static boolean check(String expr) {
        Stack s = new Stack(expr.length());

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                s.push(c);                       // kurung buka -> masuk stack
            } else if (c == ')' || c == ']' || c == '}') {
                if (s.isEmpty()) return false;   // tidak ada pasangan
                char open = (char) s.pop();
                if (!cocok(open, c)) return false;
            }
        }
        return s.isEmpty();                      // seimbang kalau stack kosong
    }

    private static boolean cocok(char open, char close) {
        return (open == '(' && close == ')')
            || (open == '[' && close == ']')
            || (open == '{' && close == '}');
    }
}
