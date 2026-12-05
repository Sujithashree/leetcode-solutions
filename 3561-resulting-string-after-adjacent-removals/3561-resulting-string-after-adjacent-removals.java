class Solution {
    public String resultingString(String s) {
        Stack<Character> st= new Stack<Character>();
        for(char ch:s.toCharArray()){
            if(st.isEmpty()) st.push(ch);
            else{
                int c=ch-'a';
                int t=st.peek()-'a';
                if(Math.abs(c-t)==1||Math.abs(c-t)==25){
                    st.pop();
                }else{
                    st.push(ch);
                }
            }
        }
        StringBuilder res= new StringBuilder("");
        while(!st.isEmpty()){
            res.append(st.pop());
        }
        return res.reverse().toString();
    }
}