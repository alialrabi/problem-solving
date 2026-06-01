package twopointers;

public class ReverseString {

    public static String reverse(String str){

        if(str == null || str.length() == 0){
            return null;
        }

        String[] arr=str.split("\\s+"); // I have two amazing children
        int n=arr.length;
        int left=0;
        int right=n-1;

        while(left<right){
            String temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }

        return String.join(" ", arr);
    }

        public static void main(String[] args) {
        System.out.println(reverse("I have two amazing children "));
    }
}
