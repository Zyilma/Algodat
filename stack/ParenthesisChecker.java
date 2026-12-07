public class ParenthesisChecker {

    public static boolean check(String expr) {
        Stack s = new Stack(expr.length());

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                s.push(c);          
            } else if (c == ')' || c == ']' || c == '}') {
                if (s.isEmpty()) return false; 
                char open = (char) s.pop();
                if (!cocok(open, c)) return false;
            }
        }
        return s.isEmpty();               
    }

    private static boolean cocok(char open, char close) {
        return (open == '(' && close == ')')
            || (open == '[' && close == ']')
            || (open == '{' && close == '}');
    }
}
