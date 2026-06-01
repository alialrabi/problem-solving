package arrays;

import java.util.Arrays;

class FindDuplicate {
     public int find(int[] nums) {
        if(nums==null || nums.length==0){
            return -1;
        }

        Arrays.sort(nums); //1,3,4,2,2

        int n=nums.length;
        for(int i=1;i<n;i++){ //1,2,3,3,4
             if(nums[i]==nums[i-1]){
                return nums[i];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        FindDuplicate findDuplicate = new FindDuplicate();
        findDuplicate.find(new int[]{1,2,3,2,4});
    }

}
