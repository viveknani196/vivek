package pratices;
public class matrix {
public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3},
                          {4, 5, 6},
                          {7, 8, 9}};                                                                                              // Top row
        for (int i = 0; i < 3; i++) {
            System.out.print(matrix[0][i] + " ");
        }                                                                                               // Right column
        for (int i = 1; i < 3; i++) {
            System.out.print(matrix[i][2] + " ");
        }                                                                                            // Bottom row
        for (int i = 1; i >= 0; i--) {
            System.out.print(matrix[2][i] + " ");
        }                                                                                              // Left column
        for (int i = 1; i >= 1; i--) {                                                                // Only one element in left column not yet printed
            System.out.print(matrix[i][0] + " ");
        }                                                                                                                      // Center
        for (int i = 1; i < 2; i++) {
            for (int j = 1; j < 2; j++) {
                System.out.print(matrix[i][j] + " ");
            }
        }
    }
}