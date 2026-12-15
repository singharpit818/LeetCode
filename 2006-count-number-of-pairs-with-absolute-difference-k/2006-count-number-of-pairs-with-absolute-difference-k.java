class Solution {
    public int countKDifference(int[] nums, int k) {
        int n = nums.length;
        int c = 0 ;
        for(int i = 0 ; i<n ; i++){
            for(int j=i ; j<n ; j++){
                int comp = Math.abs(nums[i]-nums[j]);
                if(comp==k)c++;
            }
        }
       return c; 
    }
}