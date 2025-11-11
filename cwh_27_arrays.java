public class cwh_27_arrays {
    public static void main(String[] args) {
        int [] marks = {98,45, 79, 99,80};
        // float [] marks = {98.5f,45.7f, 79, 99,80};
        System.out.println(marks.length);
        // System.out.println(marks[1]);

        for(int i=0; i<=marks.length-1; i++){
            System.out.println(marks[i]);
        }

        //reverse
        System.out.println("reverse");
        for(int i=marks.length-1; i>=0;i--){
            System.out.println(marks[i]);
        }
        System.out.println("for each loop");
        for(int element: marks){
            System.out.println(element);
        }
    }
}
