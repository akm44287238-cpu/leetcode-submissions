class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        int pref=0;
        int cut=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);

        for(int i=0;i<n;i++){
            pref=pref+nums[i];
            if(map.containsKey(pref-k)){
                cut=cut+map.get(pref-k);
            }
            if(map.containsKey(pref)){
                int temp=map.get(pref);
                map.put(pref,temp+1);
            }else{
                map.put(pref,1);
            }
        }
        return cut;


    }
}