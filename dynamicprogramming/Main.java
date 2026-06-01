package dynamicprogramming;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        int[] arr=new int[]{10,  9,  2,  5,  3,  7, 101, 18};
        System.out.println(subSeq(arr));

    }
    public static int subSeq(int[] arr){

        int n=arr.length;
        int[] db=new int[n];
        Arrays.fill(db, 1);
        for(int i=1;i<n;i++){
            for(int j=0;j<i; j++){
                if(arr[i] > arr[j]){
                    db[i]=Math.max(db[i], db[j]+1);  // [1,1,1,2,1,3,4,1]
                }
            }
        }
        return Arrays.stream(db).max().getAsInt();
    }

}
