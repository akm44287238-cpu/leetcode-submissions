class Solution {
    public boolean isAnagram(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n!=m) return false;
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                int temp=map.get(ch);
                map.put(ch,temp+1);
            }else{
                map.put(ch,1);
            }
        }

        for(int i=0;i<m;i++){
            char ch=t.charAt(i);
            if(map.containsKey(ch)){
                int temp=map.get(ch);
                if(temp==1){
                    map.remove(ch);
                }else{
                    map.put(ch,temp-1);
                }
            }else{
                return false;
            }
        }
        return true;
    }
}