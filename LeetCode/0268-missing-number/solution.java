class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int a=n*(n+1)/2;
        int ad=0;
        for(int s:nums){
            ad+=s;
        }
        return a-ad;
        
    }
}
