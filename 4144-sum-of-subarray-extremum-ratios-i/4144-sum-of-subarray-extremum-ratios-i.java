class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0;
        for(int i = 0 ; i<n ; i++){
            for(int j = i ; j<n ; j++){
                int mx = Integer.MIN_VALUE;
                int mn = Integer.MAX_VALUE;
                for(int k=i ; k<=j ; k++){
                    mx=Math.max(mx,nums[k]);
                    mn=Math.min(mn,nums[k]);
                }
              ans+=(double)mx/mn;  
            }
        }
     return ans;   
    }
}