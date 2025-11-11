import java.util.Scanner;

public class Contains_Duplicate {
    public static boolean containsDuplicate(int nums[]) {
        for(int i=0; i<nums.length-1; i++) {
            for(int j=i+1; j<nums.length; j++) {
                if(nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size: ");
        int n = sc.nextInt();
        int nums[] = new int[n];
        System.out.print("Enter Elements: ");
        for(int i=0; i<n; i++) {
            nums[i] = sc.nextInt();
        }
        boolean check = containsDuplicate(nums);
        if(check) {
            System.out.print("Array contains duplicate.");
        }
        else {
            System.out.print("Array doesn't contain duplicate.");
        }
    }
}