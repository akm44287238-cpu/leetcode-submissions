class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        int n=mat.length;
        int m=mat[0].length;

        int min=0;
        int max=(n*m)-1;
        while(min<=max){
            int mid=min+(max-min)/2;
            int row=mid/m;
            int col=mid%m;
            if(mat[row][col]>target){
                max=mid-1;
            }else if(mat[row][col]<target){
                min=mid+1;
            }else{
                return true;
            }
        }
        return false;
    }
}