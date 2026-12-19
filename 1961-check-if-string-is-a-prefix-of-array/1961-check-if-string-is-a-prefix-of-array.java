class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int k = s.length();
        String ans = "";
        for(int i = 0 ; i<n ; i++){
        ans+=words[i];
        boolean x = false;

            if(ans.length()==k){
                for(int j = 0 ; j<k ; j++){
                    if(s.charAt(j)==ans.charAt(j)) x=true;
                    else return false;
                }
                return x;

            }
        }
        
      return false;  
    }
}