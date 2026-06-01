package arrays;

class MajorityElement {
    public static int majority(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }

        int count=0;
        int candidate=0;

        for(int num:nums){ //[2,2,1,1,1,2,2]

            if(count==0){
                candidate=num;
            }

            if(candidate==num){
                count++;
            }else{
                count--;
            }
        }
        return candidate;
    }

  public static void main(String[] args) {
        System.out.println(majority(new int[]{2,2,2,5,2,4,4}));
    }
}
