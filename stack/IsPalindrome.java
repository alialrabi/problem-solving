package stack;

import java.util.*;

public class IsPalindrome {

    static class  ListNode{
        int value;
        ListNode next;
        ListNode(int value) {
            this.value = value;
        }
    }

    public static boolean isValid(ListNode head) {
        Stack<Integer> stack=new Stack<>();
        ListNode temp=head;
        while(temp != null){
            stack.push(temp.value);
            temp=temp.next;
        }

        temp=head;
        while(temp != null){
            if(stack.pop()!=temp.value){
                return false;
            }
            temp=temp.next;
        }
        return true;
    }

    public static void main(String[] args) {
        ListNode head= new  ListNode(1);
        head.next=new ListNode(2);
        head.next.next=new ListNode(3);
        head.next.next.next=new ListNode(2);
        head.next.next.next.next=new ListNode(3);
        System.out.println(isValid(head));
    }
}
