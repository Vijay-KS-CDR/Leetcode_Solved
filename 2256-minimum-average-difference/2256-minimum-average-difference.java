class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n==1)  return 0;
        long prefix[]=new long[n];
        long suffix[]=new long[n];
        prefix[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i]=nums[i]+prefix[i-1];
        }
        suffix[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            suffix[i]=nums[i]+suffix[i+1];
        }
        long ans = (long)1e9;
        int minIndex = -1;
        for(int i=0;i<n-1;i++){
            long a = prefix[i]/(i+1);
            long b= suffix[i+1]/(n-i-1);
            long value = Math.abs((prefix[i]/(i+1)) - suffix[i+1]/(n-i-1));
            if(ans>value){
                ans = value;
                minIndex = i;
            }
        }
       long  value = prefix[n-1]/(n);
        if(ans>value){
            ans = value;
            minIndex = n-1;
        }
        return minIndex;
    }
}