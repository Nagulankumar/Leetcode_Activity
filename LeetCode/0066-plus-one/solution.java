class Solution {
    public int[] plusOne(int[] a) {
        int b[]=new int[a.length+1];
        for(int i=a.length-1;i>=0;i--){
            if(a[i]<9){
                a[i]++;
                return a;
            }
                a[i]=0;
            
            

        }
        b[0]=1;
        return b;

    }
}
