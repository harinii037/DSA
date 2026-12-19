class Solution {
    public int distinctAverages(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        HashSet<Double> set=new HashSet<Double>();
        int i=0,j=n-1;
        while(i<j){
            double avg= (nums[i]+nums[j])/2.0;
            set.add(avg);
            i++;
            j--;
        }
        int cnt=0;
        for(double x: set){
            cnt++;
        }

        return cnt;

    }
}