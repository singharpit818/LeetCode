class Solution {
    public int largestMagicSquare(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int s = m>n?n:m;
        a:for(int k=s ; k>=1 ; k--){
            b:for(int i = 0 ; i<=m-k ; i++){
                c:for(int j = 0 ; j<=n-k ; j++){
                    int x,y;
                    x=i;y=j;
                    int sumd1=0;
                    while(x<i+k){
                        sumd1+=grid[x][y];
                        x++;y++;
                    }
                    x=i;y=j+k-1;
                    int sumd2=0;
                    while(x<i+k){
                        sumd2+=grid[x][y];
                        x++;y--;
                    }
                    if(sumd1!=sumd2) continue c;
                    int sum;
                    for(x=i;x<i+k;x++){
                        sum=0;
                        for(y=j;y<j+k;y++){
                            sum+=grid[x][y];
                        }
                        if(sum!=sumd1) continue c;
                    }
                    for(y=j;y<j+k;y++){
                        sum=0;
                        for(x=i;x<i+k;x++){
                            sum+=grid[x][y];
                        }
                        if(sum!=sumd1) continue c;
                    }
                    return k;
                }
            }
        }
        return 1;
    }
}