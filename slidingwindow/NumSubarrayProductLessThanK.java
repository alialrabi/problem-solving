package slidingwindow;

class NumSubarrayProductLessThanK{

  public int getSubArray(int[] nums, int k) {
        if(nums==null || nums.length==0 || k <= 1){
            return 0;
        }

        int n=nums.length;
        int left=0;
        int product=1;
        int count=0;

        for(int right=0;right<n;right++){ // [10,5,2,6], k = 100
          product*=nums[right];
          while(product>=k){
            product/=nums[left];
            left++;
          }
          count+=(right-left)+1;
        }
        return count;
    }


    public static void main(String[] args) {
        System.out.println(new NumSubarrayProductLessThanK().getSubArray(new int[]{1, 2, 3}, 0));
    }

}
