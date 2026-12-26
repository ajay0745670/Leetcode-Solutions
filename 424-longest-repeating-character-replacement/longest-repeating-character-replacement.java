class Solution {
    public int characterReplacement(String s, int k) {
       int n=s.length();
       int j=0;
       int maxFreq=0;
       int ans=0;
       int []map=new int[26];
       char st=s.charAt(0);
       int i=0;
       while(i<n){
          char ch=s.charAt(i);
          map[ch-'A']++;
          maxFreq=Math.max(maxFreq,map[ch-'A']);
          while((i-j+1)-maxFreq>k){
            map[s.charAt(j)-'A']--;
            j++;
          }
          ans=Math.max(i-j+1,ans);
          i++;
       }
       return ans;
    }
}