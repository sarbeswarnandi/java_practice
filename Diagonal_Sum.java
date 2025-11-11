import java.util.Scanner;

public class Diagonal_Sum {
    public static int diagonalSum(int matrix[][]) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum = sum + matrix[i][i];
            if(i != (matrix.length-1-i)) {
                sum = sum + matrix[i][matrix.length-1-i];
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of rows: ");
        int rows = sc.nextInt();
        int matrix[][] = new int[rows][rows];
        System.out.print("Enter the elements of the matrix: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < rows; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        int sum = diagonalSum(matrix);
        System.out.println("Diagonal Sum of the matrix is " + sum);
    }
}