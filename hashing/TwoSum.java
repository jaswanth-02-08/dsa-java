
import java.util.*;

public class TwoSum {
    static int[] twosum(int[]a,int t){
        if(a==null||a.length<2){
            return new int[]{};
        }
        int n=a.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            int need=t-a[i];
            if(map.containsKey(need)){
                return new int[]{map.get(need),i};
            }
            map.put(a[i], i);
        }
        return new int[]{};
    }
    public static void main(String[] args) {
        int[] a={2,11,15,7};
        int t=9;
        int[] r=twosum(a, t);
        System.out.println(Arrays.toString(r));
        int[] b={3,3};
        int u=6;
        System.out.println(Arrays.toString(twosum(b, u)));
        int[] c={1,2,3};
        int v=10;
        System.out.println(Arrays.toString(twosum(c, v)));
    }
}
