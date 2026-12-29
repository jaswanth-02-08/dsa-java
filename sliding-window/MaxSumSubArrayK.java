//Time Complexity: O(n)
//Space Complexity: O(1)
public class MaxSumSubArrayK {
    static int maxsumsubarrayk(int[]a,int k){
        if(a==null||k<=0||a.length<k){
            return -1;
        }
        int n=a.length;
        int left=0;
        int sum=0;
        int maxsum=Integer.MIN_VALUE;
        for(int right=0;right<n;right++){
            sum+=a[right];
            if(right-left+1==k){
                maxsum=Math.max(maxsum, sum);
                sum-=a[left];
                left++;
            }
        }
        return maxsum;
    }
    public static void main(String[] args) {
        int[] a={2,1,5,1,3,2};
        int k=3;
        int r=maxsumsubarrayk(a, k);
        System.out.println("Maximum Sum of Sub-Array with size "+k+" is: "+r);
    }
}
