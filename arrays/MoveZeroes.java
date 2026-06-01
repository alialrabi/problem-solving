package arrays;

public class MoveZeroes {

    public static void move(int[] nums) {
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0) {
                nums[j] = nums[i];
                j++;
            }
        }

        for(int k=j;k<nums.length;k++){
            nums[k]=0;
        }

    }

    public static void main(String[] args) {
        int[] arr=new int[]{0,1,0,2,12};
        move(arr);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
