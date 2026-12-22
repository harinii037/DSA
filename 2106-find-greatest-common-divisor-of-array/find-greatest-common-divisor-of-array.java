class Solution {
    int max(int[] nums){
        int max=Integer.MIN_VALUE;
        for(int x:nums){
            if(x>max) max=x;
        }
        return max;
    }

    int min(int[] nums){
        int min=Integer.MAX_VALUE;
        for(int x:nums){
            if(x<min) min=x;
        }
        return min;
    }

    public int findGCD(int[] nums) {
        int min=min(nums);
        int max=max(nums);
        for(int i=min;i>0;i--){
            if(max%i==0&&min%i==0) return i;
        }
        return 1;
    }
}