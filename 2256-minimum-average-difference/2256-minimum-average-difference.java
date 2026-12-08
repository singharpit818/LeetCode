class Solution {
    
    public int minimumAverageDifference(int[] n) {
        long[] pre = new long[n.length];
        pre[0]=n[0];
        for(int  i = 1 ; i<n.length ; i++){
            pre[i]=pre[i-1]+n[i];
        }
        long min = Long.MAX_VALUE;
            int ind = 0;
        for(int i = 0 ; i<n.length ; i++){
            long cal = 0;
            if((n.length-i-1)!=0){
            cal = Math.abs((pre[i]/(i+1))-((pre[n.length-1]-pre[i])/(n.length-i-1)));
            }
            else{
                cal = Math.abs((pre[i]/(i+1)));
            }
            if(cal<min){
                ind=i;
                // cal=min;
                min=Math.min(cal,min);
            }
        }
        return ind;
    }
}