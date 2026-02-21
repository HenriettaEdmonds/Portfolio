import java.util.Arrays;

public class LinearSearch {

    public static boolean linearSearch(int[] array, int target) {
        if (array == null)
            throw new NullPointerException("Arrays must be not-null.");
        if (array.length == 0)
            return false;

        int head = array[0];
        int[] tail = Arrays.copyOfRange(array, 1, array.length);

        if (head == target) {
            return true;
        }

        // RECURSIVE CASE: the function calling itself
        return linearSearch(tail, target);
    }

    public static void main(String[] args) {
        int[] array = { 1, 2, 3, 4, 5, 6 };
        System.out.println(linearSearch(array, 4));
    }
}
