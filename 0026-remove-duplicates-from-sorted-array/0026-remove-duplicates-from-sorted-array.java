class Solution {
    public int removeDuplicates(int[] nums) {
        Stack<Integer> stk = new Stack<>();
        int k = 0;
        for(int i:nums){
            if(stk.isEmpty()||stk.peek()!=i){
                stk.push(i);
            }
        }
        k=stk.size();
        for(int i=stk.size()-1;i>=0;i--){
            nums[i]=stk.pop();
        }
       return k;
    }
}