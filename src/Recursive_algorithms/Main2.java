package Recursive_algorithms;

public class Main2 {
    public static int BinarySum(int[] A, int i, int n){
        if (n==1) return A[i];
        else return BinarySum(A, i, n/2) + BinarySum(A, i + n/2, n-n/2);
    }
    public static void main(String[] args) {
        int[] arrays = new int[100];
        for (int i = 0; i < 100; i++){
            arrays[i] = i + 1;
        }
        int result = BinarySum(arrays, 0, 100);
        System.out.println(result);
    }
}
