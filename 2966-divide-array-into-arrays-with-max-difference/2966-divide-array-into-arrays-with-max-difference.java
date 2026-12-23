class Solution {
    public int[][] divideArray(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        int a[][] = new int[n/3][3];
        int c = 0 ;
        Boolean z = false;
        for(int i = 0 ; i<n/3 ; i++){
            // c++;
            for(int j = 0 ; j<3 ; j++){
                    a[i][j]=nums[c];

                c++;
            }
            if(a[i][2]-a[i][0]<=k && a[i][2]-a[i][1]<=k){
                z=true;
            }
            else return new int[0][0];
        }
        if(z==true)return a;
        return new int [0][0];
    }
}