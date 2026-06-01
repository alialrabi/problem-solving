package twopointers;

import java.util.Arrays;

public class TripletSum {

    public static boolean hasTripletSum(int[] arr, int target) {
        Arrays.sort(arr);  //[1, 2, 5, 7, 9, 12]
        int n = arr.length;
        if (n < 3) {
            return false;
        }
        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == target) {
                    return true;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return false;
    }
        public static void main(String[] args) {
        System.out.println(hasTripletSum(new int[]{1, 2, 5, 7, 9, 12}, 7));
    }
}
