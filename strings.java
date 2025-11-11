public class strings {
    // public static void main(String args[]){
    //     String name = "noon";
    //     System.out.println("the word is: "+name +". complexity is O(n)");
    //     System.out.println(isPalindrome(name));
    // }

    public static boolean isPalindrome(String str){
        for(int i= 0; i < str.length()/2; i++){
            int n = str.length();
            if (str.charAt(i) == str.charAt(n-1-i)){
                return true;
            }
        }
        return false;
    }


    public static float getShortestPath(String path){
        int x=0, y=0;

        for(int i=0; i<path.length(); i++){
            char dir = path.charAt(i);
            if (dir == 'N'){
                y++;
            }
            else if (dir == 'S'){
                y--;
            }
            else if (dir == 'E'){
                x++;
            }
            else if (dir == 'W'){
                x--;
            }
        }
        int X2 = x*x;
        int Y2 = y*y;
        return (float)Math.sqrt(X2 + Y2);  
    }
    // public static void main(String args[]){
    //     String path = "WNEENESENNN";
    //     // getShortestPath(path);
    //     System.out.println(getShortestPath(path));
    // }

    public static String largest (String fruits[]) {
        String largest = fruits[0];
        for(int i=1; i<fruits.length; i++){
            if (largest.compareTo (fruits[i]) < 0){
                largest = fruits[i];

            }
        }
        return largest;

    }

    // public static void main (String args[]){
    //     String fruits[] = {"apple", "mango","subha", "banana"};

    //     // String largest = fruits[0];
    //     // for(int i=1; i<fruits.length; i++){
    //     //     if (largest.compareTo (fruits[i]) < 0){
    //     //         largest = fruits[i];

    //     //     }
    //     // }
    //     System.out.println("the largest string is: "+largest(fruits));
    // }

    public static String toUpperCase(String str){
        StringBuilder sb = new StringBuilder("");

        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for (int i=1; i<str.length();i++){
            if (str.charAt(i) == ' ' && i< str.length()-1){
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));

            }
            else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }
    public static void main (String args[]){
        String str = "hi, i am subha";
        System.out.println(toUpperCase(str));
    }



}
