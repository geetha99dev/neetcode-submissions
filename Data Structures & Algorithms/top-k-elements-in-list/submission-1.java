class Solution {
    public int[] topKFrequent(int[] nums, int k) {
      //first count the freq of each ele 
      Map<Integer,Integer> fre_mp = new HashMap<>();
      for(int x: nums){
        fre_mp.put(x, fre_mp.getOrDefault(x,0)+1);
      }
      List<int[]> pairs = new ArrayList<>();
      for(var it: fre_mp.entrySet()){
        pairs.add(new int[] {it.getValue(),it.getKey()});
      }
      pairs.sort((ar1,ar2)->ar2[0]-ar1[0]);
      
      int res[] = new int[k];
      
      for(int i=0;i<k;i++){
        res[i] = pairs.get(i)[1];
      }
      return res;
     


    }
}
