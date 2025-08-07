import java.util.Stack;

public class CheckParanthesis {

    boolean checkBraces(String exp) {
        String openbracket = "[{(";
        String closedbracket = "]})";
        Stack<Character> stk = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char bracket = exp.charAt(i);
            if (openbracket.indexOf(bracket) != -1) {
                // It's an open bracket
                stk.push(bracket);
            } else if (closedbracket.indexOf(bracket) != -1) {
                // It's a closing bracket
                int index = closedbracket.indexOf(bracket);
                char expectedOpen = openbracket.charAt(index);

                if (stk.isEmpty() || stk.pop() != expectedOpen) {
                    return false;
                }
            }
        }

        return stk.isEmpty();
    }

    public static void main(String[] args) {
        CheckParanthesis chk = new CheckParanthesis();

        System.out.println(chk.checkBraces("{()}")); // true
        System.out.println(chk.checkBraces("{()]")); // false
        System.out.println(chk.checkBraces("{[()]}")); // true
        System.out.println(chk.checkBraces("{[(])}")); // false
    }
}
