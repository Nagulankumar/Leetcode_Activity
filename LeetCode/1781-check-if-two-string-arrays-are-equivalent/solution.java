class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String s1="";
        String s2="";
        for(String s:word1){
            s1+=s;
        }
        for(String w:word2){
            s2+=w;
        }
        return s2.equals(s1);
        
    }
}
