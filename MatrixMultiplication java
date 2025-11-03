import java.util.Scanner;

class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Getting input for first matrix dimensions
        System.out.print("Enter number of rows in first matrix: ");
        int rows1 = scanner.nextInt();
        System.out.print("Enter number of columns in first matrix: ");
        int cols1 = scanner.nextInt();

        // Getting input for second matrix dimensions
        System.out.print("Enter number of rows in second matrix: ");
        int rows2 = scanner.nextInt();
        System.out.print("Enter number of columns in second matrix: ");
        int cols2 = scanner.nextInt();

        // Checking if multiplication is possible
        if (cols1 != rows2) {
            System.out.println("Matrix multiplication is not possible! Columns of first matrix must be equal to rows of second matrix.");
            return;
        }

        int[][] matrix1 = new int[rows1][cols1];
        int[][] matrix2 = new int[rows2][cols2];
        int[][] productMatrix = new int[rows1][cols2];

        // Input first matrix
        System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols1; j++) {
                matrix1[i][j] = scanner.nextInt();
            }
        }

        // Input second matrix
        System
