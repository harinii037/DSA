class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int n=items.size();
        int idx=-1;
        if(ruleKey.equals("type")) idx=0;
        else if(ruleKey.equals("color")) idx=1;
        else idx=2;

        int cnt=0;
        for(int i=0;i<n;i++){
            if(ruleValue.equals(items.get(i).get(idx))){
                cnt++;
            }
        }
        return cnt;
    }
}