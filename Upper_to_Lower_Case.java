import java.util.Scanner;

public class Upper_to_Lower_Case {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the uppercase character: ");
        char c = sc.nextLine().charAt(0);
        
        System.out.println("Lowrer case of " + c + " is: " + (char)(c | ' '));
    }
}
