import java.util.Scanner;

public class Transpose_of_Matrix {
    public static void transposeMatrix(int matrix[][]) {
        int tRow = matrix[0].length;
        int tCol = matrix.length;
        int transpose[][] = new int[tRow][tCol];
        for (int i = 0; i < tRow; i++) {
            for (int j = 0; j < tCol; j++) {
                transpose[i][j] = matrix[j][i];
            }
        }
        System.out.println("The transpose of the matrix is: ");
        for (int i = 0; i < tRow; i++) {
            for (int j = 0; j < tCol; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int matrix[][] = new int[rows][cols];
        System.out.print("Enter the elements of the matrix: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        transposeMatrix(matrix);
    }
}
