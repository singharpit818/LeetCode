class Solution {
    public int minPairSum(int[] nums) {
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        Arrays.sort(nums);
        int  i = 0;
        int j = n-1;
        while(i<j){
            int res = nums[i]+nums[j];
            max = Math.max(max,res);
            i++;
            j--;

        }
return max;






        // int [] ans = new int[n/2];
        // for(int i  = 0 ; i<n/2 ; i++){
        //     ans[i]=nums[i]+nums[n-i-1];
        // }
        // Arrays.sort(ans);
        // return ans[(n/2)-1];
        
    }
}