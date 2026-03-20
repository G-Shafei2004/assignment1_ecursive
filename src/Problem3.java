public class Problem3 {
    public static int sumNumbers(int n) {
        if (n == 0) return 0;
        return n + sumNumbers(n - 1);
    }
}