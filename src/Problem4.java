public class Problem4 {
    public static int sumPowers(int b, int n) {
        if (n == 0) return 1;
        return (int)Math.pow(b, n) + sumPowers(b, n - 1);
    }
}