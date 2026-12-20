class Solution {
    public int countRatioSubarrays(int[] nums, int a, int b) {
       int n=nums.length;
       int c=0;
       for(int i=0;i<n;i++){
        int e=0;
        int o=0;
        for(int j=i;j<n;j++){
            if(nums[j]%2==0){
               e++;
            }
            else{
                o++;
            }
           if (o != 0 && (long) e * b <= (long) a * o) {
                c++;
            }
        }
       } 
       return c;
    }
}