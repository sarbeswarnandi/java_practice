import java.util.Scanner;

public class Convert_Letter_To_Uppercase {
    public static String convertToUpperCase(String str) {
        StringBuffer sb = new StringBuffer("");
        sb.append(Character.toUpperCase(str.charAt(0)));
        for(int i=1; i<str.length(); i++) {
            if(str.charAt(i-1) == ' ') {
                sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String line = sc.nextLine();
        String result = convertToUpperCase(line);
        System.out.println("The converted string is: " + result);
    }
}
