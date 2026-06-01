package slidingwindow;

class FindMaxAverage {
      public static double find(int[] nums, int k) {

        int n=nums.length;
        double max=0;
        int sum=0;

        for(int i=0;i<k;i++){   //[1,12,-5,-6,50,3]
            sum += nums[i];
        }

        max=sum;

        for(int i=k;i<n;i++){
            sum += nums[i]-nums[i-k];
            max=Math.max(max,sum);
        }

        return max/k;
    }

    public static void main(String[] args) {
        System.out.println(new FindMaxAverage().find(new int[]{1,12,-5,-6,50,3}, 4));
    }
}
