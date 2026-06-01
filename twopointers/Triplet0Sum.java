package twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Triplet0Sum {

    public static List<Integer> getTriplet0Sum(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        if (n < 3) {
            return null;
        }
        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == 0) {
                    return new ArrayList<>(Arrays.asList(arr[i], arr[left], arr[right]));
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return null;
    }
        public static void main(String[] args) {
        System.out.println(getTriplet0Sum(new int[]{-1, -3, -5, 8, 2}));
    }
}
