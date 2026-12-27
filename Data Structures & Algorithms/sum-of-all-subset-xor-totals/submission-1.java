class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public int subsetXORSum(int[] nums) {
        dfs(nums,0,new ArrayList<Integer>());
        System.out.println(ans);
        int sum=0;
        for(int i=0;i<ans.size();i++)
        {
            int val=0;
            for(int j=0;j<ans.get(i).size();j++)
            {
                val^=ans.get(i).get(j);
            }
            sum+=val;
        }
        return sum;
    }
    public void dfs(int[] nums,int ind,List<Integer> temp)
    {
        if(ind==nums.length)
        {
          
            ans.add(new ArrayList<>(temp));
            return;
        }
        List<Integer> op1=new ArrayList<>(temp);
        List<Integer> op2=new ArrayList<>(temp);
        op2.add(nums[ind]);
        dfs(nums,ind+1,op1);
        dfs(nums,ind+1,op2);
    }
}