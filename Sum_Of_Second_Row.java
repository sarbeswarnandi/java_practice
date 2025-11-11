import java.util.Scanner;

public class Sum_Of_Second_Row {
    public static int sumSecondRow(int nums[][]) {
        int sum = 0;
        for (int i = 0; i < nums[0].length; i++) {
            sum = sum + nums[1][i];
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int nums[][] = new int[rows][cols];
        System.out.print("Enter the elements of the array: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                nums[i][j] = sc.nextInt();
            }
        }
        int sum = sumSecondRow(nums);
        System.out.println("There of the 2nd row of the 2D Array is: " + sum);
    }
}
