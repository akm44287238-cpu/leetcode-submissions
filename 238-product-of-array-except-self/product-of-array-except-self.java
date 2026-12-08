class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int count=0;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                count++;
            }
            if(count==2){
                break;
            }
        }
        int ans[]=new int[n];
        if(count==2){
            for(int i=0;i<n;i++){
                ans[i]=0;
            }
            return ans;
        }else if(count==1){
            int m=1;
            int ptr=-1;
            for(int i=0;i<n;i++){
                if(nums[i]==0){
                    ptr=i;
                }else{
                    ans[i]=0;
                    m=m*nums[i];
                }
            }
            ans[ptr]=m;
            return ans;
        }else{
            int m=1;
            for(int i=0;i<n;i++){
                m=m*nums[i];
            }
            for(int i=0;i<n;i++){
                ans[i]=m/nums[i];
            }
            return ans;
        }
    }
}