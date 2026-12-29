import java.util.*;
//Time Complexity: O(n)
//Space Complexity: O(min(n,m))
public class LongestUniqueSubstring {
    static int lenghtOfLongestSubstring(String s){
        if(s==null||s.length()==0){
            return 0;
        }
        int n=s.length();
        HashSet<Character> set=new HashSet<>();
        int left=0;
        int maxLen=0;
        for(int right=0;right<n;right++){
            char c=s.charAt(right);
            while(set.contains(c)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            maxLen=Math.max(maxLen, right-left+1);
        }
        return maxLen;
    }
    public static void main(String[] args) {
        String s="abcabcbb";
        int r=lenghtOfLongestSubstring(s);
        System.out.println("Length of Longest Substring is: "+r);
    }
}
