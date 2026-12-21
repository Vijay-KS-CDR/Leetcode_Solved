class Solution {
    List<List<Integer>> lst = new ArrayList<>();
    public void finder(int arr[],int target,int i,ArrayList<Integer>temp){
        if(target==0){
            lst.add(new ArrayList<>(temp));
            return;
        }
        if(i>=arr.length || target<0) return ;

        //take
        temp.add(arr[i]);
        finder(arr,target-arr[i],i+1,temp);
        temp.remove(temp.size()-1);
        int next = i+1;
        while(next<arr.length && arr[next]==arr[i]){
            next++;
        }
        finder(arr,target,next,temp);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        finder(candidates,target,0,new ArrayList<>());
        HashSet<List<Integer>> set = new HashSet<>(lst);
        return new ArrayList<>(set);
    }
}