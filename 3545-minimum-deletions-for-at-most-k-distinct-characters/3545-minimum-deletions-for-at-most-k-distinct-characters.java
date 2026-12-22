class Solution {
    public int minDeletion(String s, int k) {
        int[] f = new int[26];

        for(char c : s.toCharArray()){
            int j = c-'a';
            f[j]++;
        }
        int c = 0;
        for(int i = 0 ; i<26 ; i++){
            if(f[i]!=0)c++;
        }
        Arrays.sort(f);
        int d = 0;
        for(int i = 0 ; i<26 ; i++){
        if(c>k){
            if(f[i]!=0){
                d+=f[i];
                c--;
            }


        }

        }
        return d;
    }
}