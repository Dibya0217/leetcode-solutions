class Solution {
    public int[][] generateMatrix(int n) {
        int number = 1;
        int i = 0, j = -1;
        int row = n, col = n;
        int dir = 1;
        int [][] mat = new int [n][n];

        while(row > 0 && col > 0) {
            for(int k = 0; k < col; k++) {
                j += dir;
                mat[i][j] = number++;
            }
            row--;
            for(int k = 0; k < row; k++) {
                i += dir;
                mat[i][j] = number++;
            }
            col--;
            dir *= -1;
        }
        return mat;
    }
}