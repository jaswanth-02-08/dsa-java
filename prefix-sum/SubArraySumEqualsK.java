import java.util.*;
public class SubArraySumEqualsK {
    static int subarraysumequalsk(int[] a,int k){
        if(a==null||a.length==0){
            return 0;
        }
        int n=a.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0, 1);
        int sum=0;
        int count=0;
        for(int i=0;i<n;i++){
            sum+=a[i];
            count+=map.getOrDefault(sum-k, 0);
            map.put(sum, map.getOrDefault(sum, 0)+1);
        }
        return count;
    }
    public static void main(String[] args) {
        int[] a={1,1,1};
        int t=2;
        int r=subarraysumequalsk(a, t);
        System.out.println(r);
        int[] b={1,-1,0};
        int c=0;
        int s=subarraysumequalsk(b, c);
        System.out.println(s);
    }
}
