class Solution {
    public int mostWordsFound(String[] sen) {
        int n=sen.length;
        int maxi=0;
        for(int i=0;i<n;i++){
            int cnt=0;
            for(char c:sen[i].toCharArray()){
                if(c==' ') cnt++;
            }
            maxi=Math.max(maxi,cnt+1);
        }
        return maxi;
    }
}