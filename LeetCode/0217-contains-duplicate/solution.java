class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> nag=new HashSet<>();
        for(int val:nums){
            if(nag.contains(val)){
                return true;
            }
            nag.add(val);
        }
        return false;
        
    }
}
