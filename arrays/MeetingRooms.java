package arrays;

import java.util.*;

public class MeetingRooms {

    public static Boolean checkMeeting(int[][] intervals){

        if(intervals==null || intervals.length==0) {
            return true;
        }
        int n = intervals.length; //[[2,4],[1,2],[7, 8],[5, 6],[6, 8]]

        Arrays.sort(intervals,(a,b)->a[0]-b[0]);

        for(int i=1;i<n;i++){
            if(intervals[i][0]<intervals[i-1][1]){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] arr = {{1,2},{3,5},{6,7},{8,10},{12,16}};
        System.out.println(checkMeeting(arr));
    }
}
