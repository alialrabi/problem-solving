package binarysearch;

public class BinarySearch {

    public int search(int[] nums, int target) {
        if(nums==null || nums.length==0){
            return -1;
        }

        int n=nums.length;
        int left=0;
        int right=n-1;

        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                return mid;
            }else if(nums[mid] > target){
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        BinarySearch bs = new BinarySearch();
        int[] nums = new int[]{-1,0,3,5,9,12};
        System.out.println(bs.search(nums, 9));
    }

}
