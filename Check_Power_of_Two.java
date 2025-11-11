import java.util.Scanner;

public class Check_Power_of_Two {
    public static boolean checkPowerOfTwo(int num) {
        if (num <= 0) {
            return false;
        }
        return (num & (num - 1)) == 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        if(checkPowerOfTwo(num)) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}
