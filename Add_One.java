import java.util.Scanner;

public class Add_One {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the numbers: ");
        int num = sc.nextInt();
        
        // -num = ~num + 1
        // -(~num) = ~(~num) + 1
        // -~num = num + 1
        System.out.println(num + " + 1 = " + (-~num));
    }
}
