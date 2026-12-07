public class PostfixEvaluator {

    public static int evaluate(String postfix) {
        Stack s = new Stack(postfix.length());

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);

            if (c == ' ') {
                continue;
            } else if (Character.isDigit(c)) {
                int num = 0;
                while (i < postfix.length() && Character.isDigit(postfix.charAt(i))) {
                    num = num * 10 + (postfix.charAt(i) - '0');
                    i++;
                }
                i--;
                s.push(num);
            } else {
                int b = s.pop();
                int a = s.pop();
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
