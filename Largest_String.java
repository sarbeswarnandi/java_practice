import java.util.Scanner;

public class Largest_String {
    public static void largestString(String array[]) {
        String largest = array[0];
        for (int i = 1; i < array.length; i++) {
            if(largest.compareTo(array[i]) < 0) {
                largest = array[i];
            }
        }
        System.out.println("The largest string is: " + largest);
    }
    public static void main(String[] args) {
        String array[] = {"apple", "banana", "mango", "orange"};
        largestString(array);
    }
}