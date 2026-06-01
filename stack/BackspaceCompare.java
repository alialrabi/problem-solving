package stack;

import java.util.*;

public class BackspaceCompare{

public static boolean compare(String s, String t) {
    return build(s).equals(build(t));
}

static String build(String s){
        Stack<Character> stack=new Stack<>();
        for(Character c: s.toCharArray()){
            if (c == '#') {
            if (!stack.isEmpty()) {
                stack.pop();
            }
        } else {
            stack.push(c);
        }
        }
        StringBuilder value=new StringBuilder();
        while(!stack.isEmpty()){
            value.append(stack.pop());
        }

        return value.toString();
    }

  public static void main(String[] args) {
        System.out.println(compare("ad#","a#d#"));
    }

}
