class Solution {
    void allSubsets(int[] arr, int i, List<Integer> ls, List<List<Integer>> ans){
        if(i==arr.length){
            ans.add(new ArrayList<Integer>(ls));
            return;
        }
        //pick
        ls.add(arr[i]);
        allSubsets(arr, i+1, ls, ans);
        //not pick
        ls.remove(ls.size()-1);
        allSubsets(arr,i+1,ls,ans);
    }

    
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans= new ArrayList<>();
        allSubsets(nums, 0, new ArrayList<Integer>(), ans);
        return ans;
    }
}