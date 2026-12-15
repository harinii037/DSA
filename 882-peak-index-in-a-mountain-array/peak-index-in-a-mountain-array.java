class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        int idx=-1;
        for(int i=0;i<n;i++){
            if(arr[i]>max) {
                max=arr[i];
                idx=i;
            }
        }
        return idx;
    }
}