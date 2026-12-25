class Solution {
    public long maxMatrixSum(int[][] matrix) {
        long sum = 0;
        int countNeg = 0;
        int smallAbsValue = Integer.MAX_VALUE;
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                sum += Math.abs(matrix[i][j]);
                if(matrix[i][j] < 0){
                    countNeg++;
                }
                smallAbsValue = Math.min(smallAbsValue, Math.abs(matrix[i][j]));
            }
        }
        if(countNeg % 2 == 0){
            return sum;
        }
        return sum - 2L*smallAbsValue;
    }
}