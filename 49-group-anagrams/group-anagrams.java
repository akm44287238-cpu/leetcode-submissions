class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans=new ArrayList<>();

        int n=strs.length;
        HashMap<String,List> map=new HashMap<>();
        for(int i=0;i<n;i++){
            char[] ch=strs[i].toCharArray();
            Arrays.sort(ch);
            String temp=new String(ch);

            if(map.containsKey(temp)){
                map.get(temp).add(strs[i]);
            }else{
                List<String> t=new ArrayList<>();
                t.add(strs[i]);
                map.put(temp,t);
            }
        }

        for(String key: map.keySet()){
            ans.add(map.get(key));
        }
        return ans;
    }
}