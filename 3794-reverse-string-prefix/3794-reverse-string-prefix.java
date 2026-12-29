class Solution {
    public String reversePrefix(String s, int k) {
        // String ans="";
        String rev = new StringBuilder(s.substring(0,k)).reverse() + s.substring(k);
        return rev;
        
    }
}