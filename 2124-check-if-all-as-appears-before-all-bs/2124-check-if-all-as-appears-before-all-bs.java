class Solution {
    public boolean checkString(String s) {
        boolean ans=false;
        for(char c:s.toCharArray()){
            if(c=='b'){
                ans=true;
            }else{
                if(ans) return false;
            }
        }
        return true;
    }
}