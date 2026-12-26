class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]>st=new Stack<>();
        int n=temperatures.length;
        int []ans=new int[n];
        ans[n-1]=0;
        st.push(new int[]{temperatures[n-1],n-1});
        for(int i=n-2;i>=0;i--){
            while(!st.isEmpty() && st.peek()[0]<=temperatures[i]){
                 st.pop();
            }
            if(st.isEmpty()){
                ans[i]=0;
            }else{
                ans[i]=st.peek()[1]-i;
            }
            st.push(new int[]{temperatures[i],i});
        }
        return ans;
    }
}