class Solution {
    public String resultingString(String s) {
        StringBuilder sb =  new StringBuilder();
        Stack<Character> stk = new Stack<>();
        for(char ch:s.toCharArray()){
            if(stk.isEmpty()){
                stk.push(ch);
                continue;
            }
            int a = stk.peek()-'a';
            if((a+1)%26==ch-'a' || a==((ch-'a')+1)%26){
                stk.pop();
            }else{
                stk.push(ch);
            }
        }
        if(stk.isEmpty()) return "";
        for(char ch:stk){
            sb.append(ch);
        }
        return sb.toString();
    }
}