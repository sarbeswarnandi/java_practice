import java.util.Scanner;

public class Fast_Exponentiation {
    public static int fastExponentiation(int base, int exponent) {
        int ans = 1;
        while (exponent > 0) {
            if((exponent&1) != 0) {
                ans = ans * base;
            }
            base = base * base;
            exponent = exponent >> 1;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base & exponent: ");
        int base = sc.nextInt();
        int exponent = sc.nextInt();
        System.out.println("Result is: " + fastExponentiation(base, exponent));
    }
}
