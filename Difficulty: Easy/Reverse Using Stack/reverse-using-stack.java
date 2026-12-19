class Solution {
    public String reverse(String s) {
        // code here
        Stack<Character>st=new Stack<>();
        int i=0;
        StringBuilder ans=new StringBuilder("");
        while(i<s.length()){
            st.push(s.charAt(i));
            i++;
        }
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        
        return ans.toString();
        
        
    }
}