class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n=grid.length;
        int[] ans=new int[2];
        //finding a
        int[] freq=new int[n*n+1];

        //finding b
        int sum=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                freq[grid[i][j]]++;
                sum+=grid[i][j];
            }
        }
        for(int i=0;i<n*n+1;i++){
            if(freq[i]==2) ans[0]=i;
        }

        int expectedSum= ((n*n)*(n*n+1))/2;
        ans[1]= expectedSum-sum+ans[0];
        return ans;
    }
}