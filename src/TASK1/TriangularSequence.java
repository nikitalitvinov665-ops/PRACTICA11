package TASK1;

public class TriangularSequence {
    public static void printTriangularSequence(int n, int current, int count) {
        if (n == 0) return;
        System.out.print(current + " ");
        if (count == current) {
            printTriangularSequence(n - 1, current + 1, 1);
        } else {
            printTriangularSequence(n - 1, current, count + 1);
        }
    }

    public static void main(String[] args) {
        int n = 10;
        printTriangularSequence(n, 1, 1);
    }
}