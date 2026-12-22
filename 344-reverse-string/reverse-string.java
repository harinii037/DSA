class Solution {
    static char[] rec(char[] arr, int i, int j){
        if(i>=j){
            return arr;
        }
        char temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        return rec(arr, i+1, j-1);
    }
    public void reverseString(char[] s) {
        rec(s,0,s.length-1);
        
    }
}