class Solution {
    static boolean rec(int n, int i){
        if(i==100) return false;
        if(Math.pow(2,i)==n) return true;
        return rec(n,i+1);
    }
    public boolean isPowerOfTwo(int n) {
        return rec(n,0);
    }
}