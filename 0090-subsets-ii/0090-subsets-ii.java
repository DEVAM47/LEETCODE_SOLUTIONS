class Solution {
    public void helper(int i,List<Integer> ans,List<List<Integer>> res,int[] nums){
        if(i==nums.length){
            res.add(new ArrayList<>(ans));
            return ;
        }
        ans.add(nums[i]);
        helper(i+1,ans,res,nums);
          ans.remove(ans.size()-1);
        while(i+1<nums.length && nums[i]==nums[i+1]) i++;
      
        helper(i+1,ans,res,nums);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
       List<List<Integer>> res=new ArrayList<>();
       List<Integer> ans=new ArrayList<>();
       helper(0,ans,res,nums);
       return res; 
    }
}