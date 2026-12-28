import java.util.*;
//Time Complexity: O(n) 
// Space Complexity: O(1)
public class ProductExceptSelf {
    static int[] productexceptself(int[]a){
        if(a==null||a.length==0){
            return new int[]{};

        }
        int n=a.length;
        int lp=1;
        int[] r=new int[n];
        for(int i=0;i<n;i++){
            r[i]=lp;
            lp*=a[i];
        }
        int rp=1;
        for(int i=n-1;i>=0;i--){
            r[i]*=rp;
            rp*=a[i];
        }
        return r;
    }
    public static void main(String[] args) {
        int[] a={1,2,3,4};
        int[] r=productexceptself(a);
        System.out.println(Arrays.toString(r));
    }
}
