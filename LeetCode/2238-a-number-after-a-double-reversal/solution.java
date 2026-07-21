class Solution {
    public boolean isSameAfterReversals(int num) {
        int digit =0;
        int or=num;
       
        while(num>0){
            digit=(digit*10)+num%10;
            num=num/10;
        }
        int reverse=0;
        while(digit>0){
            reverse=(reverse*10)+digit%10;
            digit=digit/10;
        }
        if(reverse==or){
            return true;
        }else{
            return false;
        }
        
    }
}
