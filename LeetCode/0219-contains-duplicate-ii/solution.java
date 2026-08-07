class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> nag=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(nag.containsKey(nums[i])){
                if(i-nag.get(nums[i])<=k){
                    return true;
                }

            }
            nag.put(nums[i],i);
        }
        return false;
        
    }
}
