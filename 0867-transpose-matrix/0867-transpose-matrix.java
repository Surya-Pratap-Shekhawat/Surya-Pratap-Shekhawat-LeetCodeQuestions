class Solution {
    public int[][] transpose(int[][] matrix) {
        int[][] transpose_arr = new int[matrix[0].length][matrix.length];
        for(int i = 0 ; i< matrix.length ;i++){
            for(int j = 0 ; j< matrix[i].length ; j++){
                transpose_arr[j][i] = matrix[i][j];
            }
        }
        return transpose_arr;
    }}
