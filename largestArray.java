public class largestArray {

    public static int getLargest(int numbers[]){
        int largest = Integer.MIN_VALUE;
        // int smallest = Integer1.MAX_VALUE;

        for(int i=0; i<numbers.length; i++){
            if(largest < numbers[i]){
                largest = numbers[i];
            }
            // if(smallest > numbers[i]){
            //     smallest = numbers[i];
            // }
        }
        // System.out.println("smallest value is :"+smallest);
        return largest;
    }
    public static int getSmallest(int numbers[]){
        int smallest = Integer.MAX_VALUE;

        for(int i=0; i<numbers.length; i++){
            if (smallest > numbers[i]) {
                smallest= numbers[i];
                
            }
        }
        return smallest;
    }
    public static void main(String args[]){
        int numbers[] = {1,2,6,3,5};
        // System.out.println("smallest number : " +smallest);
        System.out.println("largest val is : "+ getLargest(numbers));
        System.out.println("smallest number is : "+getSmallest(numbers));
    }
}
