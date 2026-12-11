class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length;
        int i=0,j=n-1;
        while(i<=j){
            int mid=(i+j)/2;
            boolean sort1=false;
            if(nums[i]<=nums[mid]) sort1=true;
            if(sort1){
                if(nums[i]<=target && target<=nums[mid]){
                    j=mid-1;
                }else{
                    i=mid+1;
                }
            }else{
                if(nums[mid]<=target && target<=nums[j]){
                    i=mid+1;
                }else{
                    j=mid-1;
                }
            }
            if(nums[mid]==target) return mid;
        }
        return -1;
    }
}