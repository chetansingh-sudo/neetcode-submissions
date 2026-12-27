class Solution {
    Set<List<Integer>> ans=new HashSet<>();

    public List<List<Integer>> combine(int n, int k) {
        int[] arr=new int[n+1];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=i+1;
        }
        dfs(arr,0,new ArrayList<Integer>(),k);
        return new ArrayList<>(ans);
    }
    public void dfs(int[] arr,int ind,List<Integer> temp,int k)
    {
        if(ind>=arr.length)
        {
            return;
        }
            if(temp.size()==k)
            {
                ans.add(new ArrayList<>(temp));
                return;
            }
        
        List<Integer> op1=new ArrayList<>(temp);
        List<Integer> op2=new ArrayList<>(temp);
        op2.add(arr[ind]);
        dfs(arr,ind+1,op1,k);
        dfs(arr,ind+1,op2,k);
    }
}