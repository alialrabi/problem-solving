package heap;

import java.util.PriorityQueue;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

class TopKFrequent {

    public int[] getTop(int[] nums, int k) {
        if(nums==null || nums.length==0){
                    return null;
                }

                Queue<int[]> queue=new PriorityQueue<>((a,b)->a[1]-b[1]);
                Map<Integer,Integer> map=new HashMap<>();

                for(int num: nums){
                    map.put(num, map.getOrDefault(num,0) +1);
                }

                for(Map.Entry<Integer,Integer> entry: map.entrySet()){
                    queue.offer(new int[]{entry.getKey(),entry.getValue()});

                    if(queue.size()>k){
                        queue.poll();
                    }
                }

                int[] result=new int[k];
                for(int i=0;i<k;i++){
                    result[i]=queue.poll()[0];
                }

                return result;
    }

   public static void main(String[] args) {
        int[] arr = {1,1,1,2,2,3};
        for(int num: new TopKFrequent().getTop(arr,2)){
            System.out.println(num);
        }
    }

}
