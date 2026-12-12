class Solution {
    public int[][] onesMinusZeros(int[][] g) {
        int r = g.length;
        int c = g[0].length;
        int[] rp = new int[r];
        int[] cp = new int[c];

        for(int i = 0 ; i<r ; i++){
            for(int j = 0 ; j<c ; j++){
                rp[i]+=g[i][j];
                cp[j]+=g[i][j];
        } 
        }
        for(int i = 0 ; i<r ; i++){
            for(int j = 0 ; j<c ; j++){
                g[i][j] = rp[i]+cp[j]-(r-rp[i])-(c-cp[j]);
            }
        }
        return g;
    }
}