class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> nag= new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int com=target-nums[i];
            if(nag.containsKey(com)){
                return new int[]{nag.get(com),i};
            }else{
                nag.put(nums[i],i);
            }
        }
        throw  new IllegalArgumentException("no match");
        
    }
}
