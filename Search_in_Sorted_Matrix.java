import java.util.Scanner;

public class Search_in_Sorted_Matrix {
    public static void stairCaseSearch(int matrix[][], int key) {
        int row = 0;
        int col = matrix[0].length - 1;
        while(row<=matrix.length-1 && col>=0) {
            if(matrix[row][col] == key) {
                System.out.println("Element found at (" + row + ", " + col + ") position.");
                return;
            }
            else if(matrix[row][col] > key) {
                col--;
            }
            else {
                row++;
            }
        }
        System.out.println("Element not found.");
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
        System.out.print("Enter the element to search: ");
        int key = sc.nextInt();
        stairCaseSearch(matrix, key);
    }
}
