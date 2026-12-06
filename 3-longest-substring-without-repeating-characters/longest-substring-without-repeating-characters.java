class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int ref=0;
        int max=0;
        int len=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(s.charAt(i))){
                ref=map.get(s.charAt(i));
                map.clear();
                len=0;
                i=ref;
            }else{
                map.put(s.charAt(i),i);
                len++;
                max=Math.max(len,max);
            }
        }
        return max;
    }
}