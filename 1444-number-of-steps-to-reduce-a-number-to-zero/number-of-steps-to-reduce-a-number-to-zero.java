class Solution {

    int recursion(int n){
        if(n==0){
            return 0;
        }
        if(n%2==0){
            return 1+recursion(n/2);
        }else{
            return 1+recursion(n-1);
        }
    }
    public int numberOfSteps(int num) {
        return recursion(num);
    }
}