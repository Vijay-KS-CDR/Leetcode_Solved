class Solution {
    public long findPermutationDifference(String s, String t) {
        ArrayList<Integer>[] one = new ArrayList[26];
        ArrayList<Integer>[] two = new ArrayList[26];
        for(int i=0;i<26;i++){
            one[i]=new ArrayList<>();
            two[i]=new ArrayList<>();
        }
        for(int i=0;i<s.length();i++){
            one[s.charAt(i)-'a'].add(i);
            two[t.charAt(i)-'a'].add(i);     
        }
        long ans = 0;
        for(int i=0;i<26;i++){
            for(int j=0;j<one[i].size();j++){
                ans += Math.abs(one[i].get(j)-two[i].get(j));
            }
        }
        return ans;
    }
}