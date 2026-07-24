class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int one=0;
        int two=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                one++;
                if(one>two){
                    two=one;
                }
            }
            else{
                one=0;

            }
        }
        return two;
    }
}
