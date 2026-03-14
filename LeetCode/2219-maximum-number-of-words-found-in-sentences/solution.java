class Solution {
    public int mostWordsFound(String[] s) {
        
        int m=0;
        for(int i=0;i<s.length;i++){
            int l=s[i].split(" ").length;
            if(l>m){
                m=l;
            }

        }
        return m;
        
    }
}
