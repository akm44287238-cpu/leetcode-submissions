class Solution {
    public int findMin(int[] nums) {
        int n=nums.length;
        int i=0,j=n-1;
        int min=nums[0];
        while(i<=j){
            int mid=(i+j)/2;
            boolean sorted=false;
            if(nums[i]<=nums[mid]) sorted=true;

            if(sorted){
                min=Math.min(min,nums[i]);
                i=mid+1;
            }else{
                min=Math.min(min,nums[mid]);
                j=mid-1;
            }
        }
        return min;
    }
}