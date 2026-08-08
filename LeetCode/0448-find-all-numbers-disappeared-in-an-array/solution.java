class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> nag=new HashSet<>();
        for(int val:nums){
            nag.add(val);
        }
        ArrayList<Integer> n=new ArrayList<>();
        for(int i=1;i<=nums.length;i++){
            if(!nag.contains(i)){
                n.add(i);
            }


        }
        return n;

        
    }
}
