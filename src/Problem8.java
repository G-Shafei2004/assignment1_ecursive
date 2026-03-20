public class Problem8 {
    public static void generate(int n, int k, int[] arr, int index) {
        if (index == n) {
            printArray(arr, 0);
            System.out.println();
            return;
        }
        generateHelper(n, k, arr, index, 1);
    }

    private static void generateHelper(int n, int k, int[] arr, int index, int value) {
        if (value > k) return;
        arr[index] = value;
        generate(n, k, arr, index + 1);
        generateHelper(n, k, arr, index, value + 1);
    }

    private static void printArray(int[] arr, int i) {
        if (i == arr.length) return;
        System.out.print(arr[i] + " ");
        printArray(arr, i + 1);
    }
}