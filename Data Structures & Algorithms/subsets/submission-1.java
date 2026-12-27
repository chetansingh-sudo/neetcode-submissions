class Solution {
    Set<List<Integer>> ans=new HashSet<>();
    public List<List<Integer>> subsets(int[] nums) {
        dfs(nums,0,new ArrayList<Integer>());
        return new ArrayList<>(ans);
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
