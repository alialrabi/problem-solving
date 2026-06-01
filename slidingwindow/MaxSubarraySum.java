package slidingwindow;

class MaxSubarraySum {
  public static int sum(int[] arr, int k) {

    if(arr==null || arr.length== 0 || k> arr.length){return 0;}

      int n=arr.length;
      int max=0;
      int sum=0;
      int left=0;

      for(int right=0; right<n; right++){  //[100,200,300,400]
          sum+=arr[right];
          if(right-left+1==k){
                          max=Math.max(max, sum);
              sum-=arr[left];
              left++;
          }
       }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(sum(new int[]{100, 200, 300, 400},2));
    }
}
