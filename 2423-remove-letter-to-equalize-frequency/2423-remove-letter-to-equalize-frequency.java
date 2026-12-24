class Solution {
    public boolean equalFrequency(String word) {
        int freq[]=new int[26];
        for(int i=0;i<word.length();i++){
            char a = word.charAt(i);
            freq[a-'a']++;
        }
        for(int i=0;i<26;i++){
            if(freq[i]==0) continue;
            freq[i]--;
            int max = 0;
            int min = 1000;
            for(int j:freq){
                if(j==0) continue;
                max = Math.max(max,j);
                min = Math.min(min,j);
            }
            if(max == min) return true;
            freq[i]++;
        }
        return false;
    }
}