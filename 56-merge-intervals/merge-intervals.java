class Solution {
    public int[][] merge(int[][] arr) {
        List<int[]> ans=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        List<Integer> lst=new ArrayList<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i][0])){
                int t=map.get(arr[i][0]);
                map.put(arr[i][0],t+1);
            }else{
                map.put(arr[i][0],1);
            }
            
            if(map.containsKey(arr[i][1])){
                int t=map.get(arr[i][1]);
                map.put(arr[i][1],t-1);
            }else{
                map.put(arr[i][1],-1);
            }

            if(!lst.contains(arr[i][0])){
                lst.add(arr[i][0]);
            }
            if(!lst.contains(arr[i][1])){
                lst.add(arr[i][1]);
            }
        }

        Collections.sort(lst);
        int check=0;
        int st=0;
        for(int i=0;i<lst.size();i++){
            if(check==0){
                st=i;
            }
            check=check+map.get(lst.get(i));
            if(check==0){
                ans.add(new int[]{lst.get(st),lst.get(i)});
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}