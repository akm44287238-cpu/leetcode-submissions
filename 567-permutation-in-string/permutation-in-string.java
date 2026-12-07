class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int n1=s1.length();
        int n2=s2.length();
        if(n2<n1) return false;
        HashMap<Character,Integer> match1=new HashMap<>();
        HashMap<Character,Integer> match2=new HashMap<>();

        for(int i=0;i<n1;i++){
            char ch1=s1.charAt(i);
            char ch2=s2.charAt(i);
            if(match1.containsKey(ch1)){
                int temp=match1.get(ch1);
                match1.put(ch1,temp+1);
            }else{
                match1.put(ch1,1);
            }

            if(match2.containsKey(ch2)){
                int temp=match2.get(ch2);
                match2.put(ch2,temp+1);
            }else{
                match2.put(ch2,1);
            }
        }

        if(match1.equals(match2)){
            return true;
        }
        int ptr=0;
        for(int i=n1;i<n2;i++){
            char ch=s2.charAt(ptr);
            ptr++;
            if(match2.get(ch)==1){
                match2.remove(ch);
            }else{
                int temp=match2.get(ch);
                match2.put(ch,temp-1);
            }

            char ch2=s2.charAt(i);
            if(match2.containsKey(ch2)){
                int temp=match2.get(ch2);
                match2.put(ch2,temp+1);
            }else{
                match2.put(ch2,1);
            }

            if(match2.equals(match1)){
                return true;
            }
        }
        return false;
    }
}