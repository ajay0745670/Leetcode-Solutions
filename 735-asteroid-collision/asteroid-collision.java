class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer>st=new Stack<>();
        int n=asteroids.length;
        st.push(asteroids[0]);
        for(int i=1;i<asteroids.length;i++){
            int num=asteroids[i];
            if(!st.isEmpty() &&(st.peek()>0 && num<0)){
                while(!st.isEmpty() && st.peek()>0 && Math.abs(num)>Math.abs(st.peek())){
                    st.pop();
                }
                 if (!st.isEmpty() && st.peek() > 0 && Math.abs(num) == Math.abs(st.peek())) {
                    st.pop();
                }else if(st.isEmpty() || st.peek()<0){
                    st.push(num);
                }
            }else{
                st.push(num);
            }
        }
        int s=st.size();
        int []ans=new int[s];
        for(int i=s-1;i>=0;i--){
            ans[i]=st.pop();
        }
        return ans;
    }
}