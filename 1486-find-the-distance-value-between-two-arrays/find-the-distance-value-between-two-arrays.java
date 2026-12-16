class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int n1=arr1.length;
        int n2=arr2.length;
        int cnt=0;
        for(int i=0;i<n1;i++){
            boolean isFar=true;
            for(int j=0;j<n2;j++){
                int dis=Math.abs(arr1[i]-arr2[j]);
                if(dis<=d){
                    isFar=false;
                    break;
                }
            }
            if(isFar) cnt++;
        }
        return cnt;
    }
}