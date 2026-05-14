

import java.util.*;

public class KthLargestElement {

    public static int search(int[] arr,int k){//[8,0,3,5,9,12]
        PriorityQueue<Integer> queue=new PriorityQueue<>();
        for(int i=0; i<=arr.length-1;i++){
            queue.offer(arr[i]);
            if(queue.size() > k){
                queue.poll();
            }
        }
        return  queue.peek();
    }
    
    public static void main(String[] args) {
        int[] arr = {8,0,3,5,9,12};
        System.out.println(search(arr,2));
    }
}
