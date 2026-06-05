package twopointers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        if(nums == null || nums.length<2){
            return new int[]{};
        }
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){  //[1,2,3,4,2,7,9]
            int complement =target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i],i);

        }

        return new int[]{};
    }

     public static void main(String[] args) {
         TwoSum ts = new TwoSum();
         System.out.println();
         int[] nums = ts.twoSum(new int[]{2,11,7,15}, 18);
         for(int i=0;i<nums.length;i++){
             System.out.println(nums[i]);
         }
     }
}
