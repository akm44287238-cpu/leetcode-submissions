class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int n=piles.length;
        int low=1;
        int high=piles[n-1];
        long count=0;
        int ans=piles[n-1];
        while(low<=high){
            int mid=(low+high)/2;
            count=0;
            for(int i=n-1;i>=0;i--){
                int rem=piles[i]%mid;
                int sum=piles[i]/mid;
                if(rem!=0){
                    sum++;
                }
                count=count+sum;
                
            }
            if(count<=h){
                ans=Math.min(ans,mid);
                high=mid-1;
            }else if(count>h){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }
}