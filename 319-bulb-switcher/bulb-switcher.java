class Solution {
    public int bulbSwitch(int n) {
       if(n==0)return 0;
       int ans=0;
       int curr=1;
       int inc=3;
       while(curr<=n){
           curr=curr+inc;
           ans++;
           inc=inc+2;
       }
       return ans;

    }
}