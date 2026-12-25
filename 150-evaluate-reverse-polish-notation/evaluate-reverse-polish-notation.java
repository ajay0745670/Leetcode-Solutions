class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>st=new Stack<>();
        if(tokens.length==1){
            return Integer.parseInt(tokens[0]);
        }
        for(int i=0;i<tokens.length;i++){
            String s=tokens[i];
            char f=s.charAt(0);
            if(Character.isDigit(f) ||(f=='-' && s.length()>1)){
                int num=Integer.parseInt(s);
                st.push(num);
            }else{
                int num=0;
                if(f=='+'){
                    num=st.pop()+st.pop();
                }else if(f=='-'){
                    int second=st.pop();
                    num=st.pop()-second;
                }else if(f=='*'){
                    num=st.pop()*st.pop();
                }else{
                    int second=st.pop();
                    num=st.pop()/second;
                }
                st.push(num);
            }
        }
        return st.peek();
    }
}