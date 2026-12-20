class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        List<List<Integer>> ls=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            List<Integer> curr=new ArrayList<>();
            for(int j=i;j<n;j++){
                curr.add(nums[j]);
                ls.add(new ArrayList<>(curr));
            }
        }
        int c=0;

        for(List<Integer> ks:ls){
            int cc=0;
            for(int i=0;i<ks.size();i++){
                if(ks.get(i)==target){
                    cc++;
                }
            }
            if(ks.size()/2<cc){
                c++;
            }
        }
         return c;
    }
   

}
