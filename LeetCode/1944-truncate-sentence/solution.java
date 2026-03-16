class Solution {
    public String truncateSentence(String s, int k) {
        String N="";
        String[] a=s.split(" ");
        for(int i=0;i<k;i++){
            N=N+a[i]+" ";
            

        }
        return N.trim();
        
    }
}
