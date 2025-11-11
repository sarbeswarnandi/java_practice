import java.util.*;

public class Trapping_Rainwater {
    public static void Trapped_Water(int height[]) {
        int len = height.length;
        int leftMostHeight[] = new int[len];
        leftMostHeight[0] = height[0];
        for(int i=1; i<len; i++) {
            leftMostHeight[i] = Math.max(leftMostHeight[i-1], height[i]);
        }
        int rightMostHeight[] = new int[len];
        rightMostHeight[len-1] = height[len-1];
        for(int i=len-2; i>=0; i--) {
            rightMostHeight[i] = Math.max(rightMostHeight[i+1], height[i]);
        }
        int trappedWater = 0;
        for(int i=0; i<len; i++) {
            int waterLevel = Math.min(leftMostHeight[i], rightMostHeight[i]);
            trappedWater = trappedWater + (waterLevel - height[i]);
        }
        System.out.println("Total trapped water will be: " + trappedWater);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of bars: ");
        int n = sc.nextInt();
        int height[] = new int[n];
        System.out.print("Enter the bar heights: ");
        for(int i=0; i<n; i++) {
            height[i] = sc.nextInt();
        }
        Trapped_Water(height);
    }
}
