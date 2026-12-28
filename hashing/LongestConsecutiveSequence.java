import java.util.*;

public class LongestConsecutiveSequence {
    static int longestconsecutivesequence(int[] a){
        if(a==null||a.length==0){
            return 0;
        }
        HashSet<Integer>set=new HashSet<>();
        for(int x:a){
            set.add(x);
        }
        int longest=0;
        for(int x:set){
            if(!set.contains(x-1)){
                int curr=x;
                int streak=1;
                while(set.contains(curr+1)){
                    curr++;
                    streak++;
                }
                longest=Math.max(streak, longest);
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        int[] a={0,3,7,2,5,8,4,6,0,1};
        int r=longestconsecutivesequence(a);
        System.out.println("Longest Sequence length: "+r);
    }
}
