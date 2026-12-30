class Solution {
    private void backtrack(List<List<Integer>> result,ArrayList<Integer> arr,int[] nums){
        if(arr.size()==nums.length){
            result.add(new ArrayList<>(arr));
            return;
        }
        // if(i==nums.length) return ;
        for(int i:nums){
            if(arr.contains(i)) continue;
            arr.add(i);
            backtrack(result,arr,nums);
            arr.remove(arr.size()-1);
        }
        // arr.add(nums[i]);
        // backtrack(i+1,result,arr,nums);
        // arr.remove(arr.size()-1);
        // while(i<nums.length-1 && nums[i]==nums[i+1]) i++;
        // backtrack(i+1,result,arr,nums);

    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        ArrayList<Integer> arr=new ArrayList<>();
      
        backtrack(res,arr,nums);
        return res;
        
    }
}