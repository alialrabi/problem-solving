package slidingwindow;

class MinSubArrayLen {

public static int min(int target, int[] nums) {
        if(nums==null|| nums.length==0){
            return 0;
        }

        int n=nums.length;
        int left=0;
        int sum=0;
        int count=Integer.MAX_VALUE;

        for(int right=0;right<n; right++){ //2,3,1,2,4,3
            sum+=nums[right];
            while(sum>=target){
                count=Math.min(count, right-left+1);
                sum-=nums[left];
                left++;
            }
        }
       return count == Integer.MAX_VALUE ? 0 : count;
    }

    public static void main(String[] args) {
        System.out.println(new MinSubArrayLen().min(7, new int[]{2,3,1,2,4,3}));
    }
}
