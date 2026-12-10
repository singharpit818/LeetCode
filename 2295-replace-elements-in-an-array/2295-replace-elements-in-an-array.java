class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++)  map.put(nums[i],i);
        for (int[]o:op) {
            int idx=map.get(o[0]);
            nums[idx]=o[1];
            map.put(nums[idx],idx);
        }
        return nums;
    }
}