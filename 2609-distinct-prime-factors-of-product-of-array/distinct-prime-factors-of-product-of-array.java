class Solution {
    public int distinctPrimeFactors(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            int n=num;
            for(int j=2;j*j<=n;j++){
                while(num%j==0){
                    num=num/j;
                    set.add(j);
                }
            }
            if(num>1){
                set.add(num);
            }
        }
        return set.size();
    }
}