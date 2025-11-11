import java.util.*;

public class Anagram_Check {
    public static boolean isAnagram(String str1, String str2) {
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();
        if(str1.length() == str2.length()) {
            char strArr1[] = str1.toCharArray();
            char strArr2[] = str2.toCharArray();
            Arrays.sort(strArr1);
            Arrays.sort(strArr2);
            if(Arrays.equals(strArr1, strArr2)) {
                return true;
            }
            else {
                return false;
            }
        }
        else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the 1st string: ");
        String str1 = sc.nextLine();
        System.out.print("Enter the 2nd string: ");
        String str2 = sc.nextLine();
        boolean result = isAnagram(str1, str2);
        if(result) {
            System.out.println(str1 + " and " + str2 + " are anagrams.");
        }
        else {
            System.out.println(str1 + " and " + str2 + " are not anagrams.");
        }
    }
}
