class Solution {
    public int[] closestPrimes(int left, int right) {
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=left;i<=right;i++){
            if(isPrime(i)){
                list.add(i);
            }
        }
        int []arr=list.stream().mapToInt(i->i).toArray();
        if(arr.length<2){
            return new int[]{-1,-1};
        }
        int []ans=new int[2];
        int min=arr[1]-arr[0];
        ans[0]=arr[0];
        ans[1]=arr[1];
        for(int i=2;i<arr.length;i++){
            if(arr[i]-arr[i-1]<min){
                ans[0]=arr[i-1];
                ans[1]=arr[i];
                min=ans[1]-ans[0];
            }
        }
        return ans;
    }
    public boolean isPrime(int num){
        if(num<2)return false;
        int n=num;
        for(int i=2;i*i<=n;i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
}