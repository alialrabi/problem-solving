package twopointers;

public class PalindromicSubCount {

    public  int countPalindromic(String s){    //abba
        int count=0;
        for(int i=0;i<s.length();i++){
            count += move(s,i,i);
            count += move(s, i,i+1);
        }

        return count;
    }

    public  int move(String s, int left, int right){
        int count=0;
        while(left>=0 && right<s.length()
            && s.charAt(left)==s.charAt(right)){
            count++;
            left--;
            right++;
        }
        return count;
    }

    public static void main(String[] args) {
        PalindromicSubCount p = new PalindromicSubCount();
        System.out.println(p.countPalindromic("1235321"));
    }
}
