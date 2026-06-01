package arrays;

import java.util.*;

class FindAllDuplicates {

     public List<Integer> find(int[] nums) {

       List<Integer> list=new ArrayList<>();

        if(nums==null || nums.length==0){
            return list;
        }

        int n=nums.length;

        for(int i=0;i<n;i++){  //[4,3,2,7,8,2,3,1]
            int index=Math.abs(nums[i]) -1;
            if(nums[index]<0){
                list.add(index+1);
            }
            nums[index]=-nums[index];
        }

        return list;
    }

    public static void main(String[] args) {
        FindAllDuplicates findAllDuplicates = new FindAllDuplicates();
        System.out.println(findAllDuplicates.find(new int[]{4,7,3,2,1,2,8,3}));
    }

}
