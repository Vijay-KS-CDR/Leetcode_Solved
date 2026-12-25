class Solution {
    public void  builder(Stack<Character> stk1,Stack<Integer> stk2,StringBuilder sb){
        StringBuilder temp = new StringBuilder();
         if(stk2.isEmpty()){
            while(!stk1.isEmpty()){
                char ch = stk1.pop();
                if(ch=='[' || ch==']') continue;
                temp.append(ch);
            }
            sb.append(temp.reverse().toString());
            return;
        }
        int n = stk2.pop();
        while(!stk1.isEmpty()){
            char a = stk1.pop();
            if(a=='[') break;
            temp.append(a);
        }
        String found = temp.reverse().toString();
        for(int i=0;i<n;i++){
            for(char ch:found.toCharArray()){
                stk1.push(ch);
            }
        }
    }
    public String decodeString(String s) {
        Stack<Character> stk1 = new Stack<>();
        Stack<Integer> stk2 = new Stack<>();
        StringBuilder sb = new StringBuilder();
        int nums=0;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                nums = nums*10+(ch-'0');
            }else if(ch=='['){
                stk2.push(nums);
                nums = 0;
                stk1.push(ch);
            }else if(ch==']'){
                builder(stk1,stk2,sb);
            }else{
                stk1.push(ch);
            }
        }
       builder(stk1,stk2,sb);
        return sb.toString();
    }
}