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
    int gcd(int n, int m, int i){
        if(i==0) return 1;
        if(n%i==0 && m%i==0) return i;
        return gcd(n,m,i-1);
    }
    public int findGCD(int[] nums) {
        int min=min(nums);
        int max=max(nums);
        return gcd(min,max,min);
    }
}