public class Problem7 {
    public static void fillSpiral(int n) {
        int[][] matrix = new int[n][n];
        fill(matrix, 0, n, 1);
        printMatrix(matrix, 0, 0, n);
    }

    private static void fill(int[][] matrix, int start, int size, int num) {
        if (size <= 0) return;
        if (size == 1) {
            matrix[start][start] = num;
            return;
        }


        fillTop(matrix, start, start, size - 1, num);
        num += size - 1;


        fillRight(matrix, start, start + size - 1, size - 1, num);
        num += size - 1;


        fillBottom(matrix, start + size - 1, start + size - 1, size - 1, num);
        num += size - 1;

        // Fill left column recursively
        fillLeft(matrix, start + size - 1, start, size - 1, num);

        fill(matrix, start + 1, size - 2, num + 1);
    }

    private static void fillTop(int[][] matrix, int row, int col, int count, int num) {
        if (count == 0) return;
        matrix[row][col] = num;
        fillTop(matrix, row, col + 1, count - 1, num + 1);
    }

    private static void fillRight(int[][] matrix, int row, int col, int count, int num) {
        if (count == 0) return;
        matrix[row][col] = num;
        fillRight(matrix, row + 1, col, count - 1, num + 1);
    }

    private static void fillBottom(int[][] matrix, int row, int col, int count, int num) {
        if (count == 0) return;
        matrix[row][col] = num;
        fillBottom(matrix, row, col - 1, count - 1, num + 1);
    }

    private static void fillLeft(int[][] matrix, int row, int col, int count, int num) {
        if (count == 0) return;
        matrix[row][col] = num;
        fillLeft(matrix, row - 1, col, count - 1, num + 1);
    }

    private static void printMatrix(int[][] matrix, int i, int j, int n) {
        if (i == n) return;
        if (j == n) {
            System.out.println();
            printMatrix(matrix, i + 1, 0, n);
            return;
        }
        System.out.print(matrix[i][j] + "\t");
        printMatrix(matrix, i, j + 1, n);
    }
}