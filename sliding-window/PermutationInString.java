import java.util.Arrays;

public class PermutationInString {

    static boolean checkInclusion(String s1,String s2){
        if(s1==null||s2==null||s2.length()==0){
            return false;
        }
        if(s1.length()>s2.length()){
            return false;
        }
        int n=s2.length();
        int[] s1Freq=new int[26];
        int[] s2Freq=new int[26];
        for(char c:s1.toCharArray()){
            s1Freq[c-'a']++;
        }
        int left=0;
        for(int right=0;right<n;right++){
            char c=s2.charAt(right);
            s2Freq[c-'a']++;
            if(right-left+1==s1.length()){
                if(Arrays.equals(s1Freq, s2Freq)){
                    return true;
                }
                s2Freq[s2.charAt(left)-'a']--;
                left++;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        String s1="ab";
        String s2="eidbaooo";
        boolean r=checkInclusion(s1, s2);
        System.out.println(r);
    }
}