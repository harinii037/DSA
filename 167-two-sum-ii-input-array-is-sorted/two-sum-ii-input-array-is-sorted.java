class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> mp=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            int rem=target-nums[i];
            if(mp.containsKey(rem)){
                return new int[] {mp.get(rem)+1,i+1};
            }
            mp.put(nums[i],i);
        }
        return new int[2];
    }
}