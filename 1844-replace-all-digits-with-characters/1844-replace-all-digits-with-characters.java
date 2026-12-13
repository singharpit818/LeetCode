class Solution {
    public String replaceDigits(String s) {
        String ans = "";
        for(int i = 0 ; i<s.length() ; i++){
            if(i%2!=0){
                int con = s.charAt(i)-'0';
                int x = s.charAt(i-1)-'a'+con;
                ans+=(char)(x+'a');
            }
            else ans+=s.charAt(i);
            
        }
        return ans;
    }
}