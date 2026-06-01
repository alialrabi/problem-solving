package slidingwindow;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

class FruitIntoBaskets {

    public static int totalFruit(int[] fruits) {
        int n=fruits.length;
        int left=0;
        int max=0;
        Map<Integer, Integer> map=new HashMap<>();

        for(int right=0;right<n;right++){ //[1,1,2,3,]
            int f=fruits[right];
            map.put(f, map.getOrDefault(f,0)+1);
            while(map.size()>2){
                int lf=fruits[left];
                map.put(lf,map.get(lf)-1);
                if(map.get(lf)==0){
                    map.remove(lf);
                }
                left++;
            }
            max=Math.max(max, right-left+1);
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(totalFruit(new int[]{1,2,3,2,2}));
    }

}
