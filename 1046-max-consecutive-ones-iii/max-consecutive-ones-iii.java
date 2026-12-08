class Solution {
    public int longestOnes(int[] nums, int k) {
        int st=0;
        int max=0;
        int n=nums.length;
        int count=0;

        for(int i=0;i<n;i++){
            if(nums[i]==0){
                    count++;
            }
            while(count>k){
                if(nums[st]==0){
                    count--;
                }
                st++;
            }
            int len=i-st+1;
            max=Math.max(len,max);
        }
        return max;
    }
}