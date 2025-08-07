import java.util.Stack;

public class InfixToPostFix {

    int precedence(char ch) {
        if (ch == '^') return 3;
        else if (ch == '*' || ch == '/') return 2;
        else if (ch == '+' || ch == '-') return 1;
        else return -1;
    }

    String convertToPostFix(String exp) {
        String res = "";
        Stack<Character> stk = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                // Operand
                res += ch;
            } else if (ch == '(') {
                stk.push(ch);
            } else if (ch == ')') {
                while (!stk.isEmpty() && stk.peek() != '(') {
                    res += stk.pop();
                }
                if (!stk.isEmpty() && stk.peek() == '(') {
                    stk.pop();
                }
            } else {
                // Operator
                while (!stk.isEmpty() && precedence(ch) <= precedence(stk.peek())) {
                    res += stk.pop();
                }
                stk.push(ch);
            }
        }

        while (!stk.isEmpty()) {
            res += stk.pop();
        }

        return res;
    }

    public static void main(String[] args) {
        InfixToPostFix f = new InfixToPostFix();

        System.out.println("Postfix of 5+(9-3)/3: " + f.convertToPostFix("5+(9-3)/3"));
        System.out.println("Postfix of a+b-(c+d)*e/f: " + f.convertToPostFix("a+b-(c+d)*e/f"));
    }
}
