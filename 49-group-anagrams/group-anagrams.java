class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>map=new HashMap<>();
        int n=strs.length;
        for(int i=0;i<n;i++){
            char []arr=strs[i].toCharArray();
            Arrays.sort(arr);
            String curr=new String(arr);
            if(!map.containsKey(curr)){
                List<String>list=new ArrayList<>();
                list.add(strs[i]);
                map.put(curr,list);
            }else{
                map.get(curr).add(strs[i]);
            }
        }
        List<List<String>>ans=new ArrayList<>();
        Set<String>set=map.keySet();
        for(String key:set){
            List<String>temp=map.get(key);
            ans.add(temp);
        }
        return ans;
    }
}