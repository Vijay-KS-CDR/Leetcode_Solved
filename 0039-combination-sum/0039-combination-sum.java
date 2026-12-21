class Solution {
    List<List<Integer>> lst =  new ArrayList<>();
    public void finder(int arr[],int target,ArrayList<Integer> temp,int sum,int idx){
    
        if(sum==target){
            lst.add(new ArrayList<>(temp));
            return;
        }

        if(idx>=arr.length || sum > target) return;

        //take
        temp.add(arr[idx]);
        finder(arr,target,temp,sum+arr[idx],idx);
        temp.remove(Integer.valueOf(arr[idx]));
        finder(arr,target,temp,sum,idx+1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        finder(candidates,target,new ArrayList<>(),0,0);
        return lst;
    }
}