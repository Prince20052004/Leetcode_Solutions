class Solution {
    int[][] dp;
    public int solve(int j, int keep, int[][] grid){
        int n=grid.length;
        int m=grid[0].length;
        if(j>=m)
            return 0;
        if(dp[j][keep]!=-1)
            return dp[j][keep];
        int minAns=Integer.MAX_VALUE, cost=0;
        for(int i=0; i<n; i++){
            cost+=(grid[i][j]!=keep)?1:0;
        }
        for(int option=0; option<=9; option++){
            if(option==keep)
                continue;
            minAns=Math.min(minAns, cost+solve(j+1, option, grid));
        }
        return dp[j][keep]=minAns;
    }
    public int minimumOperations(int[][] grid) {
        int minAns=Integer.MAX_VALUE;
        int n=grid.length;
        int m=grid[0].length;
        dp=new int[m][10];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        for(int keep=0; keep<=9; keep++){
            minAns=Math.min(minAns, solve(0, keep, grid));
        }
        return minAns;
    }
}