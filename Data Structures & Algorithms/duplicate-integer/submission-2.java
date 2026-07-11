class Solution {
    public boolean hasDuplicate(int[] nums) {
       Set<Integer> uniq = new HashSet<>();
        for(int n: nums){
            uniq.add(n);
        }
        return uniq.size() != nums.length;
        //  size() for Collections (Set, List, Map).
        //  length (property) for Arrays (int[]).
        //  length() (method) for Strings 
    }
}