package matrix;

public class hot73 {

    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int [] row = new int[m];
        int[] col = new int[n];

        for (int i = 0; i < m; i++) {
            for (int i1 = 0; i1 < n; i1++) {
                if (matrix[i][i1] == 0) {
                    row[i] = 1;
                    col[i1] = 1;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            if(row[i]==1){
                for (int i1 = 0; i1 < n; i1++) {
                    matrix[i][i1]=0;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if(col[i]==1){
                for (int i1 = 0; i1 < m; i1++) {
                    matrix[i1][i]=0;
                }
            }
        }

    }

}
