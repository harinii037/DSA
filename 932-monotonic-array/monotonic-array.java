class Solution {
    public boolean isMonotonic(int[] arr) {
        int n=arr.length;
        boolean inc=true, dec=true;
        for(int i=0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                inc=false;
                break;
            }
        }

        for(int i=0;i<n-1;i++){
            if(arr[i]<arr[i+1]){
                dec=false;
                break;
            }
        }
        if(inc==true||dec==true) return true;
        return false;
    }
}