class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n=grid.length;
        int[] ans=new int[2];
        //finding a
        Map<Integer,Integer> mp=new HashMap<>();

        //finding b
        int sum=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                mp.put(grid[i][j],mp.getOrDefault(grid[i][j],0)+1);
                sum+=grid[i][j];
            }
        }
        for(int key: mp.keySet()){
            if(mp.get(key)==2) ans[0]=key;
        }

        int expectedSum= ((n*n)*(n*n+1))/2;
        ans[1]= expectedSum-sum+ans[0];
        return ans;
    }
}