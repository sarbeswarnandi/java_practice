import java.util.*;

public class Search_in_Rotated_Sorted_Array {
    public static int searchInArray(int nums[], int target) {
        int s = 0;
        int e = nums.length - 1;
        while(s < e) {
            int mid = (s + e) / 2;
            if(nums[mid] >= nums[0]) {
                s = mid + 1;
            }
            else{
                e = mid;
            }
        }
        int pivot = s;
        if((target >= nums[pivot])&&(target <= nums[nums.length-1])) {
            s = pivot;
            e = nums.length - 1;
        }
        else{
            s = 0;
            e = pivot-1;
        }
        while(s <= e) {
            int mid = (s+e)/2;
            if(nums[mid] == target) {
                return mid;
            }
            else if(nums[mid] > target) {
                e = mid - 1;
            }
            else {
                s = mid + 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int nums[] = new int[n];
        System.out.print("Enter array elements: ");
        for(int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.print("Enter the element to be searched: ");
        int target = sc.nextInt();
        int index = searchInArray(nums, target);
        if(index >= 0) {
            System.out.println("Target is found at index " + index);
        }
        else {
            System.out.println("Target is not found.");
        }        
    }
}
