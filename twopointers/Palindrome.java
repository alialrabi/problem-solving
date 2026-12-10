public class Palindrome {

boolean palindrome(String s) {
    if (s == null || s.isEmpty()) {
        return false;
    }

    int right = s.length() - 1;
    char[] arr = s.toCharArray();

    for (int left = 0; left < arr.length / 2; left++) {
        if (arr[left] != arr[right]) {
            return false;
        }
        right--;
    }

    return true;
}

public static void main(String[] args) throws InterruptedException {
        Palindrome app=new Palindrome();
        System.out.println(app.palindrome("AlilA"));
    }
}
