class Solution {
    public String reversePrefix(String word, char ch) {
        int c = 0;
        for(char w : word.toCharArray()){
            if(w==ch){
                break; 
            }
            c++;
        }
        if(c==word.length())return word;
        String str = "";
        for(int i = c ; i>=0 ; i-- ){
            str+=word.charAt(i);
        }
        str+=word.substring(c+1);
        return str;
    }
}