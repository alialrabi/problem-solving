package slidingwindow;

class CharacterReplacement {

    public static int countReplacement(String s, int k) {
        int n=s.length();
        int maxFreq=0;
        int max=0;
        int[] arr=new int[26];
        int left=0;
        for(int right=0;right<n;right++){ // "AABABBA", k = 1
            arr[s.charAt(right)-'A']++;
            maxFreq=Math.max(maxFreq, arr[s.charAt(right)-'A']);

            while((right-left+1)-maxFreq>k){
                arr[s.charAt(left)-'A']--;
                left++;
            }

            max=Math.max(max,right-left+1);

        }
        return max;
    }

    public static void main(String[] args) {
        countReplacement("AABABBA",1);
    }
}
