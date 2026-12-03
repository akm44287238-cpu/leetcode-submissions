class Solution {
    public boolean isPalindrome(String s) {
        int n=s.length();
        int i=0,j=n-1;
        s=s.toLowerCase();

        while(i<j){
            int pre=(int)s.charAt(i);
            int post=(int)s.charAt(j);
            if(pre<48 || (pre>57 && pre<97) || pre>122){
                i++;
            }else if(post<48 || (post>57 && post<97) || post>122){
                j--;
            }else{
                if(pre==post){
                    i++;
                    j--;
                }else{
                    return false;
                }
            }
        }
        return true;
    }
}