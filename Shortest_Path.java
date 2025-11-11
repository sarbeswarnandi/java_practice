import java.util.Scanner;

public class Shortest_Path {
    public static float findShortestPath(String route) {
        int x = 0;
        int y = 0;
        for(int i=0; i<route.length(); i++) {
            char dir = route.charAt(i);
            if(dir == 'E') {
                x++;
            }
            else if(dir == 'W') {
                x--;
            }
            else if(dir == 'N') {
                y++;
            }
            else {
                y--;
            }
        }
        int X2 = x*x;
        int Y2 = y*y;
        return (float)Math.sqrt(X2+Y2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the route string: ");
        String route = sc.nextLine();
        System.out.println("The shortest distance is: " + findShortestPath(route));
    }
}
