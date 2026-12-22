class Solution {
    static int rec(int n){
        if(n<=9){
            return n;
        }
        return rec(n%10+rec(n/10));
    }
    public int addDigits(int n) {
        return rec(n);
    }
}