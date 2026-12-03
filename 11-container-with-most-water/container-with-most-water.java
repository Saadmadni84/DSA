class Solution {
    public int maxArea(int[] h) {
      int l=0;
      int r=h.length-1;
      int max=0;
      while(l<=r){
        int min=Math.min(h[l],h[r]);
        max=Math.max(max,min*(r-l));
        if(h[l]<h[r]){
            l++;
        }
        else{
            r--;
        }
      }
      return max;
    }
}