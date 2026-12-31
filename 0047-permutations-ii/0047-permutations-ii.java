class Solution {
    public void helper(List<Integer> ans,int[] nums,List<List<Integer>> res,boolean[] check){
        if(ans.size()==nums.length){
            res.add(new ArrayList<>(ans));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(check[i]) continue;
            if(i>0 && nums[i]==nums[i-1] && !check[i-1]) continue;
            check[i]=true;
            ans.add(nums[i]);
            helper(ans,nums,res,check);
            ans.remove(ans.size()-1);
            check[i]=false;
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ans=new ArrayList<>();
        boolean[] check=new boolean[nums.length];

        helper(ans,nums,res,check);
        return res;
    }
}