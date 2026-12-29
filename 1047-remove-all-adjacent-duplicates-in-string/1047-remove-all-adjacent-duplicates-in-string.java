class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st=new Stack<>();
        
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            // if adjacent equal pop logic
            if(!st.empty() && st.peek() == ch){
                st.pop();
            }
            else{
                st.push(ch);
            }
        }
        StringBuilder ans=new StringBuilder();
        while(!st.empty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
        
        
    }
}