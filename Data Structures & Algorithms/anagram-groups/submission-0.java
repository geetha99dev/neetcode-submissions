class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0) return new ArrayList<>();
        HashMap<String,List<String>> mp = new HashMap<>();
        for(String s: strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String keyy = String.valueOf(arr);
            if(!mp.containsKey(keyy)){
                 mp.put(keyy,new ArrayList());
            }
             mp.get(keyy).add(s);
        }
      return new ArrayList(mp.values());
    }
}
