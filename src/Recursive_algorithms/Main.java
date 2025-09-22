package Recursive_algorithms;

public class Main {
    public static long Power(int x, int n) {
        if (n==0) return 1;
        if (n % 2 != 0) {
            long y = Power(x, (n-1)/2);
            return x*y*y;
        }
        else {
            long y = Power(x, n/2);
            return y*y;
        }
    }
    public static void main(String[] args) {
        int x = 5;
        int n = 16;
        System.out.println(Power(x, n));
    }
}