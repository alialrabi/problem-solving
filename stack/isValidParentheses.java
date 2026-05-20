
import java.util.*;

public class isValidParentheses {

    public static boolean isValid(String s) {
        
        Stack<Character> deque = new Stack<>();
        for (char c : s.toCharArray()) { // {[()]}
            if (c == '{' || c == '[' || c == '(') {
                deque.push(c);
            } else {
                if (deque.isEmpty()) {
                    return false;
                }
                char top = deque.pop();
                if (top == '{' && c != '}') {
                    return false;
                }

                if (top== '[' && c != ']') {
                    return false;
                }

                if (top == '(' && c != ')') {
                    return false;
                }
            }
        }
            return  deque.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()"));
    }
}
