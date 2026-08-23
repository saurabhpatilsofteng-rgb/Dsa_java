
public class Main {

    // =========================================================
    // Helper Method: Print Matrix
    // =========================================================

    static void printMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0;
                 j < matrix[i].length;
                 j++) {

                System.out.print(
                        matrix[i][j] + " "
                );
            }

            System.out.println();
        }
    }


    // =========================================================
    // 1. Print Matrix
    // =========================================================

    static void printMatrixProblem(
            int[][] matrix) {

        System.out.println(
                "1. Matrix:"
        );

        printMatrix(matrix);
    }


    // =========================================================
    // 2. Print Matrix Row-wise
    // =========================================================

    static void printRowWise(
            int[][] matrix) {

        System.out.print(
                "2. Row-wise: "
        );

        for (int i = 0;
             i < matrix.length;
             i++) {

            for (int j = 0;
                 j < matrix[i].length;
                 j++) {

                System.out.print(
                        matrix[i][j] + " "
                );
            }
        }

        System.out.println();
    }


    // =========================================================
    // 3. Print Matrix Column-wise
    // =========================================================

    static void printColumnWise(
            int[][] matrix) {

        System.out.print(
                "3. Column-wise: "
        );

        int rows = matrix.length;
        int columns = matrix[0].length;

        for (int j = 0;
             j < columns;
             j++) {

            for (int i = 0;
                 i < rows;
                 i++) {

                System.out.print(
                        matrix[i][j] + " "
                );
            }
        }

        System.out.println();
    }


    // =========================================================
    // 4. Find Sum of All Elements
    // =========================================================

    static int matrixSum(
            int[][] matrix) {

        int sum = 0;

        for (int i = 0;
             i < matrix.length;
             i++) {

            for (int j = 0;
                 j < matrix[i].length;
                 j++) {

                sum += matrix[i][j];
            }
        }

        return sum;
    }


    // =========================================================
    // 5. Find Largest Element
    // =========================================================

    static int findLargest(
            int[][] matrix) {

        int largest =
                Integer.MIN_VALUE;

        for (int i = 0;
             i < matrix.length;
             i++) {

            for (int j = 0;
                 j < matrix[i].length;
                 j++) {

                if (matrix[i][j] > largest) {

                    largest =
                            matrix[i][j];
                }
            }
        }

        return largest;
    }


    // =========================================================
    // 6. Transpose a Matrix
    // =========================================================

    static int[][] transpose(
            int[][] matrix) {

        int rows = matrix.length;
        int columns = matrix[0].length;

        int[][] result =
                new int[columns][rows];

        for (int i = 0;
             i < rows;
             i++) {

            for (int j = 0;
                 j < columns;
                 j++) {

                result[j][i] =
                        matrix[i][j];
            }
        }

        return result;
    }


    // =========================================================
    // 7. Rotate Matrix by 90 Degrees
    // Clockwise
    // =========================================================

    static void rotate90Degrees(
            int[][] matrix) {

        int n = matrix.length;

        // Step 1: Transpose
        for (int i = 0;
             i < n;
             i++) {

            for (int j = i + 1;
                 j < n;
                 j++) {

                int temp =
                        matrix[i][j];

                matrix[i][j] =
                        matrix[j][i];

                matrix[j][i] =
                        temp;
            }
        }

        // Step 2: Reverse every row
        for (int i = 0;
             i < n;
             i++) {

            int left = 0;
            int right = n - 1;

            while (left < right) {

                int temp =
                        matrix[i][left];

                matrix[i][left] =
                        matrix[i][right];

                matrix[i][right] =
                        temp;

                left++;
                right--;
            }
        }
    }


    // =========================================================
    // 8. Search Element in Matrix
    // =========================================================

    static boolean searchMatrix(
            int[][] matrix,
            int target) {

        for (int i = 0;
             i < matrix.length;
             i++) {

            for (int j = 0;
                 j < matrix[i].length;
                 j++) {

                if (matrix[i][j] == target) {
                    return true;
                }
            }
        }

        return false;
    }


    // =========================================================
    // 9. Spiral Traversal of Matrix
    // =========================================================

    static void spiralTraversal(
            int[][] matrix) {

        int top = 0;
        int bottom = matrix.length - 1;

        int left = 0;
        int right = matrix[0].length - 1;

        System.out.print(
                "9. Spiral Traversal: "
        );

        while (top <= bottom
                && left <= right) {

            // Left to Right
            for (int j = left;
                 j <= right;
                 j++) {

                System.out.print(
                        matrix[top][j]
                                + " "
                );
            }

            top++;


            // Top to Bottom
            for (int i = top;
                 i <= bottom;
                 i++) {

                System.out.print(
                        matrix[i][right]
                                + " "
                );
            }

            right--;


            // Right to Left
            if (top <= bottom) {

                for (int j = right;
                     j >= left;
                     j--) {

                    System.out.print(
                            matrix[bottom][j]
                                    + " "
                    );
                }

                bottom--;
            }


            // Bottom to Top
            if (left <= right) {

                for (int i = bottom;
                     i >= top;
                     i--) {

                    System.out.print(
                            matrix[i][left]
                                    + " "
                    );
                }

                left++;
            }
        }

        System.out.println();
    }


    // =========================================================
    // 10. Set Matrix Zeroes
    // =========================================================

    static void setMatrixZeroes(
            int[][] matrix) {

        int rows = matrix.length;
        int columns = matrix[0].length;

        boolean firstRowZero = false;
        boolean firstColumnZero = false;


        // Check first row
        for (int j = 0;
             j < columns;
             j++) {

            if (matrix[0][j] == 0) {

                firstRowZero = true;
                break;
            }
        }


        // Check first column
        for (int i = 0;
             i < rows;
             i++) {

            if (matrix[i][0] == 0) {

                firstColumnZero = true;
                break;
            }
        }


        // Use first row and first column
        // as markers
        for (int i = 1;
             i < rows;
             i++) {

            for (int j = 1;
                 j < columns;
                 j++) {

                if (matrix[i][j] == 0) {

                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }


        // Set rows to zero
        for (int i = 1;
             i < rows;
             i++) {

            if (matrix[i][0] == 0) {

                for (int j = 1;
                     j < columns;
                     j++) {

                    matrix[i][j] = 0;
                }
            }
        }


        // Set columns to zero
        for (int j = 1;
             j < columns;
             j++) {

            if (matrix[0][j] == 0) {

                for (int i = 1;
                     i < rows;
                     i++) {

                    matrix[i][j] = 0;
                }
            }
        }


        // First row
        if (firstRowZero) {

            for (int j = 0;
                 j < columns;
                 j++) {

                matrix[0][j] = 0;
            }
        }


        // First column
        if (firstColumnZero) {

            for (int i = 0;
                 i < rows;
                 i++) {

                matrix[i][0] = 0;
            }
        }
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== MATRIX PROGRAMS ==========\n"
        );


        // -----------------------------------------------------
        // 1. Print Matrix
        // -----------------------------------------------------

        int[][] matrix1 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        printMatrixProblem(matrix1);


        // -----------------------------------------------------
        // 2. Print Row-wise
        // -----------------------------------------------------

        printRowWise(matrix1);


        // -----------------------------------------------------
        // 3. Print Column-wise
        // -----------------------------------------------------

        printColumnWise(matrix1);


        // -----------------------------------------------------
        // 4. Sum of All Elements
        // -----------------------------------------------------

        System.out.println(
                "4. Sum of Elements: "
                        + matrixSum(matrix1)
        );


        // -----------------------------------------------------
        // 5. Largest Element
        // -----------------------------------------------------

        System.out.println(
                "5. Largest Element: "
                        + findLargest(matrix1)
        );


        // -----------------------------------------------------
        // 6. Transpose
        // -----------------------------------------------------

        int[][] matrix6 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] transposed =
                transpose(matrix6);

        System.out.println(
                "6. Transpose:"
        );

        printMatrix(transposed);


        // -----------------------------------------------------
        // 7. Rotate 90 Degrees
        // -----------------------------------------------------

        int[][] matrix7 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        rotate90Degrees(matrix7);

        System.out.println(
                "7. Rotate 90 Degrees Clockwise:"
        );

        printMatrix(matrix7);


        // -----------------------------------------------------
        // 8. Search Element
        // -----------------------------------------------------

        int target = 5;

        boolean found =
                searchMatrix(
                        matrix1,
                        target
                );

        System.out.println(
                "8. Search " + target
                        + ": "
                        + found
        );


        // -----------------------------------------------------
        // 9. Spiral Traversal
        // -----------------------------------------------------

        int[][] matrix9 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        spiralTraversal(matrix9);


        // -----------------------------------------------------
        // 10. Set Matrix Zeroes
        // -----------------------------------------------------

        int[][] matrix10 = {
                {1, 2, 3},
                {4, 0, 6},
                {7, 8, 9}
        };

        setMatrixZeroes(matrix10);

        System.out.println(
                "10. Set Matrix Zeroes:"
        );

        printMatrix(matrix10);
    }
}