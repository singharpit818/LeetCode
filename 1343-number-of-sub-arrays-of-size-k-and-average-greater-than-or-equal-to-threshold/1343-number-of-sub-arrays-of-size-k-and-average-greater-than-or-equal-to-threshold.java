class Solution {
    public int numOfSubarrays(int[] arr, int k, int t) {
        int n = arr.length;
        int ans = 0;
        for(int i = 0 ; i<=n-k ; i++){
            int c = 0;
            for(int j = i ; j<(k+i) ; j++){
                c+=arr[j];
            }
            if((c/k)>=t) ans++;
        }
      return ans;  
    }
}