class Solution {
    public void helper(int i,int sum,int target,int len,ArrayList<Integer> ans,List<List<Integer>> res,int[] nums){
       
        if(sum==target){
            if(ans.size()==len) res.add(new ArrayList<>(ans));
            return ;
        }
         if(i==nums.length || sum>target) return ;
    
        ans.add(nums[i]);
        helper(i+1,sum+nums[i],target,len,ans,res,nums);
        ans.remove(ans.size()-1);
        helper(i+1,sum,target,len,ans,res,nums);


    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        int[] nums={1,2,3,4,5,6,7,8,9};
        List<List<Integer>> res=new ArrayList<>();
        helper(0,0,n,k,new ArrayList<>(),res,nums);
    return res;}
}