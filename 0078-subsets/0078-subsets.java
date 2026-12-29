class Solution {
    public void back(int i, List<List<Integer>>  res,ArrayList<Integer> ans,int[] nums){
        if(i>=nums.length){
            res.add(new ArrayList<>(ans));
            return ;
        }
        ans.add(nums[i]);
        back(i+1,res,ans,nums);
        ans.remove(ans.size()-1);
        back(i+1,res,ans,nums);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        ArrayList<Integer> ans=new ArrayList<>();

        back(0,res,ans,nums);
        return res;
    }
}