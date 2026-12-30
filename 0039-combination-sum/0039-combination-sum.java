class Solution {
    public void helper(int i,int sum,int target,int[] nums,List<List<Integer>> res,List<Integer> ans){
        
        if(sum==target){
            res.add(new ArrayList<>(ans));
            return ;
        }
        if(i>=nums.length || sum>target) return;
        ans.add(nums[i]);
        helper(i,sum+nums[i],target,nums,res,ans);
         ans.remove(ans.size()-1);
        helper(i+1,sum,target,nums,res,ans);

    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ans=new ArrayList<>();
        helper(0,0,target,nums,res,ans);
return res;
    }
}