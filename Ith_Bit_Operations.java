import java.util.Scanner;

public class Ith_Bit_Operations {
    public static int getIthBit(int num, int i) {
        int bitMask = 1<<i;
        if((num&bitMask) == 0) {
            return 0;
        }
        else {
            return 1;
        }
    }
    public static int setIthBit(int num, int i) {
        // This function return the number after setting the ith bit to 1
        int bitMask = 1<<i;
        return (num | bitMask);
    }
    public static int clearIthBit(int num, int i) {
        // This function return the number after setting the ith bit to 0
        int bitMask = ~(1<<i);
        return (num & bitMask);
    }
    public static int updateIthBit(int num, int i, int newBit) {
        // This function update the ith bit according to the choice
        if(newBit == 1) {
            return setIthBit(num, i);
        }
        else {
            return clearIthBit(num, i);
        }
    }
    public static int clearLastIBits(int num, int i) {
        // This function makes last i bits 0
        int bitMask = (~0)<<i;
        // ~0 = (-1)10 = (11111111)2
        // (~0)<<i = (11111111)<<i = 11111...00
        return (num & bitMask);
    }
    public static int clearRangeOfBits(int num, int i, int j) {
        int a = (~0)<<(j+1);
        // Same way as in clearLastIBits(int num, int i) function.
        int b = (1<<i)-1;
        // 00000001 => 2^1 - 1
        // 00000011 => 2^2 - 1
        // 00000111 => 2^3 - 1
        // 000011..(i) => 2^i - 1 = (1<<i) - 1 [According to the formula a<<b=a*2^b]
        int bitMask = a|b;
        return (num & bitMask);        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number and index: ");
        int num = sc.nextInt();
        int ind = sc.nextInt();
        System.out.println(clearRangeOfBits(num, ind, 4));
    }
}