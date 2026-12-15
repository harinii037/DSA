class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int n=nums.length;
        int[] ans=new int[2];
        int[] freq=new int[n];//till n is enough since the elements are from 0 to n-1
        int idx=0;
        for(int i=0;i<n;i++){
            freq[nums[i]]++;
        }

        for(int i=0;i<n;i++){
            if(freq[i]==2){
                ans[idx++]=i;
            }
        }
        return ans;
    }
}