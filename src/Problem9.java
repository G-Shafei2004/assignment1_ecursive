public class Problem9 {
    public static void permute(char[] str, int index) {
        if (index == str.length - 1) {
            System.out.println(new String(str));
            return;
        }
        permuteHelper(str, index, index);
    }

    private static void permuteHelper(char[] str, int index, int i) {
        if (i == str.length) return;
        swap(str, index, i);
        permute(str, index + 1);
        swap(str, index, i);
        permuteHelper(str, index, i + 1);
    }

    private static void swap(char[] str, int i, int j) {
        char temp = str[i];
        str[i] = str[j];
        str[j] = temp;
    }
}