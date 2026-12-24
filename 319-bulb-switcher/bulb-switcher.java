class Solution {
    public int bulbSwitch(int n) {
       if(n==0)return 0;
       if(n<3)return 1;
       int ans=1;
       int curr=3;
       int inc=5;
       int realinc=0;
       int prev=curr;
       while(curr<n){
           curr=curr+inc;
           ans++;
           inc=inc+2;
       }
       return ans;

    }
}