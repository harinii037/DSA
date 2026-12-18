class Solution {
    String reverse(String s,int start, int end){
        char[] c=s.toCharArray();
        while(start<end){
            char temp=c[start];
            c[start]=c[end];
            c[end]=temp;
            start++;
            end--;
        }
        s=new String(c);
        return s;
    }
    public String reversePrefix(String word, char ch) {
        int idx=-1;
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)==ch){
                idx=i;
                break;
            }
        }
        if(idx==-1) return word;
        return reverse(word,0,idx);
    }
}