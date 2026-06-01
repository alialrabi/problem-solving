package twopointers;

public class ContainerWithMostWater {

    public static int contain(int[] arr){

        int n=arr.length;
        int left=0;
        int right=n-1;
        int res=0;
        while(left<right){  //[2, 1, 8, 6, 4, 6, 5, 5]
            int water=Math.min(arr[left],arr[right]) * (right-left);
            res=Math.max(res, water);
            if(arr[left]<arr[right]){
                left++;
            }
            else{
                right--;
            }

        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {2, 9, 8, 6, 4, 6, 5, 5};
        System.out.println(contain(arr));
    }
}
