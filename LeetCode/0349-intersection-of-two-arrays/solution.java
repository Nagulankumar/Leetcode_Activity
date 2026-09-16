class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer>nag=new HashSet<>();
        HashSet<Integer>sen=new HashSet<>();
        for(int n:nums1){
            nag.add(n);
        }
        for(int s:nums2){
            if(nag.contains(s)){
                sen.add(s);
            }
        }
        int[] a=new int[sen.size()];
        int i=0;
        for(int r:sen){
            a[i]=r;
            i++;
        }
        return a;
        
    }
}
