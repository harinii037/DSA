class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int[] ans=new int[2];
        int c1=0, c2=0;
        HashMap<Integer,Integer> mp1=new HashMap<>();
        HashMap<Integer,Integer> mp2=new HashMap<>();

        for(int x: nums1){
            mp1.put(x,mp1.getOrDefault(x,0)+1);
        }

        for(int x: nums2){
            mp2.put(x,mp2.getOrDefault(x,0)+1);
        }
        
        for(int x:nums1){
            if(mp2.containsKey(x)){
                c1++;
            }
        }

        for(int x:nums2){
            if(mp1.containsKey(x)){
                c2++;
            }
        }

        ans[0]=c1;
        ans[1]=c2;

        return ans;
    }
}