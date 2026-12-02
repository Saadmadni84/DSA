
class Solution {
    public List<String> generateParenthesis(int n) {
       List<String> ls=new ArrayList<>();
       
       helper("",0,0,n,ls);
       return ls;
    }
    private void helper(String s,int o, int c,int max,List<String> ls){
        if(s.length()==max*2){
            ls.add(s);
            return;
        }
        if(o<max){
            helper(s+'(',o+1,c,max,ls);
        }
        if(c<o){
           
             helper(s+')',o,c+1,max,ls);
        }
    }
}