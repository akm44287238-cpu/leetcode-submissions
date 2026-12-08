class Solution {
    public void sortColors(int[] nums) {
        int zeros=0;
        int ones=0;
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(nums[i]==0) zeros++;
            if(nums[i]==1) ones++;
        }
        for(int i=0;i<n;i++){
            if(ones==0 && zeros==0) nums[i]=2;
            else if(zeros==0){
                nums[i]=1;
                ones--;
            }else{
                nums[i]=0;
                zeros--;
            }
        }
    }
}