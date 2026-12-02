class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashSet<Integer> st = new HashSet<>();
        int n=nums.length;

        for(int i=0;i<n;i++){
            st.add(nums[i]);
            if(st.contains(target-nums[i])){
                int ans[]=new int[2];
                ans[0]=i;
                for(int j=0;j<i;j++){
                    if(nums[j]==target-nums[i]){
                        ans[1]=j;
                        return ans;
                    }
                }
            }
        }
        return new int[]{0};
    }
}