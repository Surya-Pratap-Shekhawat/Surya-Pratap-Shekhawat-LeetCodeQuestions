class Solution {
    public int diagonalSum(int[][] mat) {
        // int total = 0;
        // for(int i=0 ; i < mat.length ; i++){
        //     total+= mat[i][i];
        //     total+= mat[i][mat.length - 1 -i];
        // }
        // if(mat.length %2 != 0){
        //     total -= mat[(mat.length)/2][(mat.length)/2];
        // }
        // return total;





        //2ND REVISION
        int sum = 0;
        int len = mat.length;
        for(int i = 0 ; i < len ; i++){
            for(int j = 0 ; j < len ; j++){
                if(i == j){
                    sum+= mat[i][j];
                }
                if(j == len-1-i && i!=j){
                    sum+= mat[i][j];
                }
            }
        }
        return sum;
    }


}