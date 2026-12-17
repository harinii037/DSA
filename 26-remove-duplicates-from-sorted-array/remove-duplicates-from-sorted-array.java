class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length<2) return nums.length;
        int i=0,j=0;
        while(i<nums.length-1){
            if(nums[i]==nums[i+1]){
                i++;
            }else{
                nums[j+1]=nums[i+1];
                j++;
                i++;
            }
        }
        return j+1;

        
    }
}