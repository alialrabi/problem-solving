package heap;

import java.util.*;

public class KthLargestElement {

    public static int getElement(int[] nums,int k){//[8,0,3,5,9,12]
         PriorityQueue<Integer> minHeap = new PriorityQueue<>();
         for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] arr = {8,0,3,5,9,12};
        System.out.println(getElement(arr,2));
    }
}
