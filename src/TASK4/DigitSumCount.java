public class DigitSumCount {
    public static int countNumbers(int k, int s, int current, int length) {
        if (length == k) {
            return (s == 0) ? 1 : 0;
        }
        int total = 0;
        int start = (length == 0) ? 1 : 0;
        for (int digit = start; digit <= 9; digit++) {
            if (s >= digit) {
                total += countNumbers(k, s - digit, current * 10 + digit, length + 1);
            }
        }
        return total;
    }

    public static void main(String[] args) {
        int k = 2, s = 5;
        System.out.println(countNumbers(k, s, 0, 0));
    }
}