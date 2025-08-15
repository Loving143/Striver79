package pracice;

import java.util.ArrayList;
import java.util.List;

public class SetMatxrizero {
public static void main(String[] args) {
	int[][] matrix = {
            {1, 2, 3},
            {4, 0, 6},
            {7, 8, 9}
        };
	List<String> l = new ArrayList<>();
    int m = matrix.length;
    int n = matrix[0].length;
    System.out.println("Matrix size: " + m + " x " + n);

    // Step 1: Find all zero positions
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (matrix[i][j] == 0) {
                String pos = i + "," + j;
                l.add(pos);
            }
        }
    }

    for (String coord : l) {
        String[] s = coord.split(",");
        int row = Integer.parseInt(s[0]);
        int col = Integer.parseInt(s[1]);

        for (int ii = 0; ii < n; ii++) {
            matrix[row][ii] = 0;
        }
        for (int ii = 0; ii < m; ii++) {
            matrix[ii][col] = 0;
        }
    }

    // Step 3: Print updated matrix
    System.out.println(" Printing the matrix.");
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            System.out.print(matrix[i][j] + " ");
        }
        System.out.println();
    }
}
}
