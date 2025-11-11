import java.util.Scanner;

public class Odd_or_Even {
    public static void oddOrEven(int num) {
        if((num&1) == 0) {
            System.out.print(num + " is a Even Number");
        }
        else {
            System.out.print(num + " is a Odd Number");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        oddOrEven(num);
    }
}
