class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> nag=new HashMap<>();
        for(char ch:s.toCharArray()){
            nag.put(ch,nag.getOrDefault(ch,0)+1);

        }
        for(char ch:t.toCharArray()){
            if(!nag.containsKey(ch)){
                return false;
            }
            nag.put(ch,nag.get(ch)-1);
            if(nag.get(ch)==0){
                nag.remove(ch);
            }
        }
        return nag.isEmpty();
    }
}
