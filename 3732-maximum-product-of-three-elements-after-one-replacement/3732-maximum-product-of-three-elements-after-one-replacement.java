class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long a = Math.abs((long) nums[0]*nums[1] );
        long b = Math.abs((long) nums[nums.length-1]*nums[nums.length-2]);
        long c = Math.abs((long)nums[nums.length-1]*nums[0]);
        return (long)Math.max(a,Math.max(b,c))*(long)(1e5);
    }
}