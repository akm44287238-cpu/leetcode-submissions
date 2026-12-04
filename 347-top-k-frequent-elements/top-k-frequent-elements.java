class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(map.containsKey(nums[i])){
                int t=map.get(nums[i]);
                map.put(nums[i],t+1);
            }else{
                map.put(nums[i],1);
            }
        }
        int[] ans=new int[k];

        for(int i=0;i<k;i++){
            int max=0;
            int ent=0;
            for(int key:map.keySet()){
                if(max<map.get(key)){
                    max=map.get(key);
                    ent=key;
                }
            }
            ans[i]=ent;
            map.remove(ent);
        }
        return ans;
    }
}