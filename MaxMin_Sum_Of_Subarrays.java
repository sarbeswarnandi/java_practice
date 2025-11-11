import java.util.*;

public class MaxMin_Sum_Of_Subarrays {
    public static void minSubarraySum(int arr[]) {
        int maximum = Integer.MIN_VALUE;
        int minimum = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++) {
            for(int j=i; j<arr.length; j++) {
                int sum = 0;
                for(int k=i; k<=j; k++) {
                    sum = sum + arr[k];
                }
                if(sum > maximum) {
                    maximum = sum;
                }
                if(sum < minimum) {
                    minimum = sum;
                }
            }
        }
        System.out.println("Maximum Sum = " + maximum);
        System.out.println("Minimum Sum = " + minimum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        System.out.print("Enter the array elements: ");
        for(int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        minSubarraySum(arr);
    }
}
