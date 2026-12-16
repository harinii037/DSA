class Solution {
    public List<List<Integer>> findDifference(int[] arr1, int[] arr2) {
        List<List<Integer>> ls=new ArrayList<>();
        int n1=arr1.length;
        int n2=arr2.length;
        List<Integer> ans1=new ArrayList<>();
        List<Integer> ans2=new ArrayList<>();
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<n1;i++){
            boolean exists1=false;
            for(int j=0;j<n2;j++){
                if(arr1[i]==arr2[j]){
                    exists1=true;
                    break;
                }
            }
            if(!exists1){
                hs.add(arr1[i]);
            } 
        }
        for(int x:hs){
            ans1.add(x);
        }
        hs.clear();
        for(int j=0;j<n2;j++){
            boolean exists2=false;
            for(int i=0;i<n1;i++){
                if(arr1[i]==arr2[j]){
                    exists2=true;
                    break;
                }
            }
            if(!exists2) hs.add(arr2[j]);
        }
        for(int x:hs){
            ans2.add(x);
        }
        hs.clear();
        ls.add(ans1);
        ls.add(ans2);
        return ls;

    }
}