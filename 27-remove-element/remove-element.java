class Solution {
    public int removeElement(int[] arr, int val) {
        int n=arr.length;
        int i=0,j=0;
        while(i<n){
            if(arr[i]==val){
                i++;
            } else{
                arr[j]=arr[i];
                i++;
                j++;
            }
        }
        int k=j;
        while(j<n){
            arr[j++]=0;
        }

        return k;
    }
}