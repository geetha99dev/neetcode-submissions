class Solution {
    public int[] productExceptSelf(int[] nums) {
    //   [x y u i w  r]
    //   pref prod [1     , x ,  xy,  xyu, xyui, xyuiw]
    //   suff prod [yuiwr, uiwr, iwr,  wr,  r,     1]
    //    [yuiwr,xuiwr,xyiwr,]
 int n = nums.length;
       int pref[] = new int[n];
       int suff[] = new int[n];
      pref[0] =1;
       for(int i=1;i<n;i++){
            pref[i] = pref[i-1]*nums[i-1];
       }
       suff[n-1] = 1;
       for(int j= n - 2;j>=0;j--){
        suff[j] = suff[j+1]*nums[j+1];
       }
       int ans[] = new int[n];
        for(int i =0;i<n;i++){
        ans[i] = pref[i]*suff[i];
       }

       return ans;

    }
}  
