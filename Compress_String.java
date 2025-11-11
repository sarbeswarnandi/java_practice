import java.util.Scanner;

public class Compress_String {
    public static String compressString(String str) {
        StringBuffer sb = new StringBuffer("");
        for(int i=0; i<str.length(); i++) {
            int count = 1;
            while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)) {
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if(count > 1){
                sb.append(count);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String line = sc.nextLine();
        System.out.println("The compressed string is: " + compressString(line));
    }
}