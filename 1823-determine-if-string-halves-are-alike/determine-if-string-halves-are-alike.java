class Solution {
    boolean isVowel(char c){
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U'){
            return true;
        }
        return false;
    }
    public boolean halvesAreAlike(String s) {
        int n=s.length();
        int mid=n/2;
        int firstHalfCnt=0, secHalfCnt=0;
        for(int i=0;i<mid;i++){
            if(isVowel(s.charAt(i))){
                firstHalfCnt++;
            }
        }

        for(int i=mid;i<n;i++){
            if(isVowel(s.charAt(i))){
                secHalfCnt++;
            }
        }

        if(firstHalfCnt==secHalfCnt) return true;
        return false;
    }
}