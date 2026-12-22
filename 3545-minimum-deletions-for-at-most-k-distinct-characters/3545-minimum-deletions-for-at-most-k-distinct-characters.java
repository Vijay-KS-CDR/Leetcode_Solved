class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[26];
        for(char ch:s.toCharArray()){
            arr[ch-'a']++;
        }
        int deletions = 0;
        Queue<Integer> q = new PriorityQueue<>();
        int cnt = 0;
        for(int i:arr){
            if(i>0){
               q.add(i);
               cnt++;
            }
        }
        int rem = cnt-k;
        while(rem-->0){
            deletions += q.poll();
        }
        return deletions;
    }
}