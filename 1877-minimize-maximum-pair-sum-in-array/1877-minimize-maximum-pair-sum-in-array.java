class Solution {
    public int minPairSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int [] ans = new int[n/2];
        for(int i  = 0 ; i<n/2 ; i++){
            ans[i]=nums[i]+nums[n-i-1];
        }
        Arrays.sort(ans);
        return ans[(n/2)-1];
        
    }
}