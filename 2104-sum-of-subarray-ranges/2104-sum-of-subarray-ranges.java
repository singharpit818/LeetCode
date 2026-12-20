class Solution {
    public long subArrayRanges(int[] nu) {
        int n = nu.length;
        long c = 0;
        for(int i = 0 ; i<n ; i++){
            for(int j = i ; j<n ; j++){
                int mx = Integer.MIN_VALUE;
                int mn = Integer.MAX_VALUE;
                for(int k = i ; k<=j ; k++){
                    mx=Math.max(mx,nu[k]);
                    mn=Math.min(mn,nu[k]);
                }
                c+=mx-mn;
            }
        }
        return c;
    }
}