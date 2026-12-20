class Solution {
    int[] reverse(int[] arr, int start, int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        return arr;
    }
    public boolean check(int[] nums) {
        int idx=-1;
        for(int i=nums.length-1;i>0;i--){
            if(nums[i-1]>nums[i]){
                idx=i-1;
                break;
            }
        }
        reverse(nums,0,idx);
        reverse(nums,idx+1,nums.length-1);

        for(int i=0;i<nums.length-1;i++){
            if(nums[i]<nums[i+1]){
                return false;
            }
        }
        return true;
    }
}