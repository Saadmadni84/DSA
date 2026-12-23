class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max=0;
        int l=0;
        int r=0;
        int [] lastseen=new int[128];
        Arrays.fill(lastseen,-1);
        while(r<s.length()){
            char ch=s.charAt(r);
            if(lastseen[ch]>=l){
                l=lastseen[ch]+1;
            }
            lastseen[ch]=r;
            max=Math.max(max,r-l+1);
            r++;
        }
        return max;
    }
}
