import java.util.Scanner;

public class Count_LowerCase_Vowels {
    public static int countLowerCaseVowels(String str) {
        int count = 0;
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u') {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String str = sc.nextLine();
        int result = countLowerCaseVowels(str);
        System.out.println("There are " + result + " lowercase vowels in this string.");
    }
}
