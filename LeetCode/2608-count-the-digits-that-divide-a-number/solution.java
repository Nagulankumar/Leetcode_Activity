class Solution {
    public int countDigits(int num) {
        int original=num;
        int n=0;
        while(num>0){
            int d=num%10;
            num=num/10;
            if(original%d==0){
                n++;

            }
        }
        return n;
        
    }
}
