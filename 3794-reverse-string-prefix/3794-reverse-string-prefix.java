class Solution {
    public String reversePrefix(String s, int k) {
        String st = "";
        String ans = "";
        for(int i = 0 ; i<k ; i++){
            st+=s.charAt(i);
        }
        for(int i = k-1 ; i>=0 ; i--){

            ans+=st.charAt(i);
        }
        ans+=s.substring(k);
        return ans;
    }
}