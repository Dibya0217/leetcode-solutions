class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;
        int n = mat.length;
        int sum1 = 0;
        int sum2 = 0;
        for(int i = 0; i < mat.length; i++) {
            sum1 += mat[i][i];
            sum2 += mat[i][n - i -1];
        }
        sum = sum1 + sum2;
        if(n % 2 != 0) sum -= mat[n/2][n/2];
        return sum;
    }
}