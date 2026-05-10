public class MatrixMultiplication {
    public static void main(String[] args) {

        // Matrix A (2x2)
        int[][] A = {
                {1, 2},
                {3, 4}
        };

        // Matrix B (2x2)
        int[][] B = {
                {5, 6},
                {7, 8}
        };

        int rowsA = A.length;
        int colsA = A[0].length;

        int rowsB = B.length;
        int colsB = B[0].length;

        // Check multiplication condition
        if (colsA != rowsB) {
            System.out.println("Matrix multiplication not possible");
            return;
        }

        // Result matrix
        int[][] C = new int[rowsA][colsB];

        // Matrix multiplication using 3 nested loops
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // Print result matrix
        System.out.println("Result Matrix:");

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}