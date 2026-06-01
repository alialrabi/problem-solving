package slidingwindow;

import java.util.HashMap;
import java.util.Map;

class LengthOfLongestSubstring {

   public  int getLength(String s) {

        if(s == null || s.length() == 0){
            return 0;
        }

        int n=s.length();
        int left=0;
        int max=0;

        Map<Character, Integer> map= new HashMap<>();
        for(int right=0;right< n;right++)                        //eghghhgg
        {
            Character c=s.charAt(right);
            if(map.containsKey(c)){
                left=Math.max(left,map.get(c)+1);  //get last index of c
            }
            map.put(c,right);
            max=Math.max(max,right-left+1);
        }
          return max;
    }

    public static void main(String[] args) {
        System.out.println(new LengthOfLongestSubstring().getLength("alia"));
    }
}

