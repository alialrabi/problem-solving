package arrays;

import java.util.*;

public class InsertInterval {

public static int[][] insert(int[][] intervals,int[] newInterval){

        int i=0;
        int n=intervals.length;
        List<int[]> result=new ArrayList<>();  //intervals = {1,3},{6,9}}, newInterval = [2,5]

        if(n==0){
            return new int[][]{newInterval};
        }

        while(i<n && newInterval[0]>intervals[i][1]){
            result.add(intervals[i]);
            i++;
        }

        while(i<n && newInterval[1]>=intervals[i][0]){
            newInterval[0] =  Math.min(intervals[i][0], newInterval[0]);
            newInterval[1] =  Math.max(intervals[i][1], newInterval[1]);
            i++;
        }
        result.add(newInterval);

        while(i<n){
            result.add(intervals[i]);
            i++;
        }
        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {

        int[][] arr = {{1,3},{6,9}};
        int[] newInterval = new int[]{2,5};
        for(int i=0;i<insert(arr, newInterval).length;i++){
            for(int j=0;j<insert(arr, newInterval)[i].length;j++){
                System.out.print(insert(arr, newInterval)[i][j]+"-- ");
            }
        }
    }
}
