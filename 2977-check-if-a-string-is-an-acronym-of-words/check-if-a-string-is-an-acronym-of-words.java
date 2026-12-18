class Solution {
    public boolean isAcronym(List<String> words, String s) {
        int n=words.size();
        String comp="";
        for(String x: words){
            comp=comp+x.charAt(0);
        }
        if(comp.equals(s)) return true;
        return false;
    }
}