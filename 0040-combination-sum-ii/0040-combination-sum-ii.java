class Solution {
    public void helper(int i,List<Integer> ans,int target,List<List<Integer>> res,int[] nums,int sum ){
        if(sum==target){
            res.add(new ArrayList<>(ans));
            return ;
        }
        if(i>=nums.length || sum >target) return ;
        ans.add(nums[i]);

        helper(i+1,ans,target,res,nums,sum+nums[i]);
        ans.remove(ans.size()-1);
        while(i<nums.length-1 && nums[i]==nums[i+1]) i++;
        
        helper(i+1,ans,target,res,nums,sum);
    }
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res=new ArrayList<>();
        helper(0,new ArrayList<>(),target,res,nums,0);
        return res;
    }
}