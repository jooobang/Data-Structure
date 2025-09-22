package Recursive_algorithms;

public class Main3 {
    public static long[] linearFib(int n){
        if (n <= 1) return new long[]{n,0};
        else {
            long[] prev = linearFib(n-1);
            return new long[] {prev[0]+ prev[1],prev[0]};
        }
    }
    public static void main(String[] args) {
        int limit = 50;
        for (int i = 0; i <= limit; i++) {
            long fib = linearFib(i)[0];
            System.out.println(fib);
        }
    }
}