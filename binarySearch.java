import java.util.Scanner;

public class binarySearch {
    public static int binarySearch(int numbers[], int key){
        int start =0, end = numbers.length-1;

        while (start<= end) {
            int mid = (start+end)/2;

            //comparison
            if(numbers[mid] == key){
                return mid;
            }
            if(numbers[mid] < key){//right
                start = mid+1;
            }else{//lesf
                end = mid-1;
            }
        }
        return -1;
    }

    public static void main(String args[]){
        int numbers[] = {2,4,6,8,9,10,12,14};
        // int key =10;
        Scanner sc = new Scanner(System.in);
        System.out.println("put key= ");
        int key = sc.nextInt();

        System.out.println("index is " +binarySearch(numbers, key));
    }
}
