class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;
        
        for(int k=n-1;k>1;k--){
            if(k<n-1 && nums[k]==nums[k+1]){
                continue;
            }
            int i=0;
            int j=k-1;
            while(i<j){
                int target=nums[k]*(-1);
                int sum=nums[i]+nums[j];
                if(sum>target){
                    j--;
                }else if(sum<target){
                    i++;
                }else{
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    ans.add(temp);
                    i++;
                    j--;
                    while(i<j){
                        if(nums[i]==nums[i-1]){
                            i++;
                        }else{
                            break;
                        }
                    }
                    while(i<j){
                        if(nums[j]==nums[j+1]){
                            j--;
                        }else{
                            break;
                        }
                    }
                }
            }
        }
        return ans;
    }
}