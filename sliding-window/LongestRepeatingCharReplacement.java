//Time Complexity: O(n)
//Space Complexity: O(1)
public class LongestRepeatingCharReplacement {
    static int characterReplacement(String s,int k){
        if(s==null||s.length()==0){
            return 0;
        }
        int n=s.length();
        int[] freq=new int[26];
        int left=0;
        int maxLen=0;
        int maxFreq=0;
        for(int right=0;right<n;right++){
            char c=s.charAt(right);
            freq[c-'A']++;
            maxFreq=Math.max(maxFreq, freq[c-'A']);
            while((right-left+1)-maxFreq>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
    public static void main(String[] args) {
        String s="AABABBA";
        int k=1;
        int r=characterReplacement(s, k);
        System.out.println(r);
    }
}
