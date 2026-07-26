class Solution {
    public int findNumbers(int[] nums) {
        int digit=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            while(nums[i]>0){
                nums[i]=nums[i]/10;
                digit++;
            }
            if(digit%2==0){
                count++;
                
            }
            digit=0;
           
        }
        return count;

        
    }
}
