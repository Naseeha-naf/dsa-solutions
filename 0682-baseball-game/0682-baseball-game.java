class Solution {
    public int calPoints(String[] operations) {
        int n=operations.length;
        int sum=0;
        Stack<Integer> st= new Stack<>();
        for(int i=0;i<n;i++){
            String s=operations[i];
            if(s.equals("C")){
                st.pop();

            }
            else if(s.equals("D")){
                int j=st.peek();
                st.push(j*2);
                
            }
            else if(s.equals("+")){
                int k=st.peek();
                st.pop();
                int l=st.peek();
                st.push(k);
                int f=k+l;
                st.push(f);            
            }
            else{
                int v=Integer.parseInt(s);
                st.push(v);
            }

        }
        for(int i=0;i<st.size();i++){
            sum+=st.get(i);
        }
        return sum;
        
    }
}