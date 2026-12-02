class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;

        int[] arr=nums.clone();
        Arrays.sort(arr);

        int i=0,j=n-1;
        while(i<j){
            int sum=arr[i]+arr[j];
            if(sum>target){
                j--;
            }else if(sum<target){
                i++;
            }else{
                int ind1=-1,ind2=-1;
                for(int a=0;a<n;a++){
                    if(nums[a]==arr[i] && ind1==-1){
                        ind1=a;
                    }else if(nums[a]==arr[j]){
                        ind2=a;
                    }
                }
                return new int[]{ind1,ind2};
            }
        }
        return new int[]{0};
    }
}