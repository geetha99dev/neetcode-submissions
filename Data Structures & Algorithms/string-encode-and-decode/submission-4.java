class Solution {

    public String encode(List<String> strs) {
       String  comb = "";
      if(strs.size() ==0 ) return "";
        //hello , word, you 
        // 51$hello4$word3$you
       for(var st:strs){
        int len = st.length();
        comb += Integer.toString(len) + "#" + st;
       }
       //parse comb 
       return comb;
    }

    public List<String> decode(String str) {
         if(str=="") return new ArrayList<>();
             List<String> ans = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = str.indexOf('#', i);
            int len = Integer.parseInt(str.substring(i, j));
            ans.add(str.substring(j + 1, j + 1 + len));
            i = j + 1 + len;
        }
        return ans;
    }
}
