package matrix;

import java.util.ArrayList;
import java.util.List;

public class hot54 {

    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();

        if (matrix == null || matrix.length == 0) {
            return res;
        }

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            //向右遍历
            for (int i = left; i <= right; i++) {
                res.add(matrix[top][i]);
            }

            top++;

            //向下遍历
            for (int i = top; i <= bottom; i++) {
                res.add(matrix[i][right]);
            }

            right--;

            //向左遍历
            if (top <=bottom) {
                for (int i = right; i >= left; i--) {
                    res.add(matrix[bottom][i]);
                }
                bottom--;
            }

            //向上遍历
            if (left <=right) {
                for (int i = bottom; i >= top; i--) {
                    res.add(matrix[i][left]);
                }
                left++;
            }
        }

        return res;

    }


}
