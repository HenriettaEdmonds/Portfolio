import java.util.Arrays;

class RecursiveOps {
    public static int getRecursiveSumOfEvens(int[] array) {
        if (array == null)
            throw new NullPointerException("Arrays must be not-null.");

        if (array.length == 0)
            return 0;

        int head = array[0];
        int[] tail = Arrays.copyOfRange(array, 1, array.length);

        if (head % 2 == 0) {
            return head + getRecursiveSumOfEvens(tail);
        } else {
            return getRecursiveSumOfEvens(tail);
        }

    }

    public static int countEvenDivisors(int[] array, int number) {
        if (array == null)
            throw new NullPointerException("Arrays must be not-null.");

        // BASE CASE
        if (array.length == 0)
            return 0;

        int head = array[0];
        int[] tail = Arrays.copyOfRange(array, 1, array.length);

        if (number % head == 0) {
            return 1 + countEvenDivisors(tail, number);
        } else {
            return countEvenDivisors(tail, number);
        }

    }

    public static void main(String[] args) {
        int[] array = { 1, 2, 3, 4, 5, 6 };
        System.out.println(countEvenDivisors(array, 42));
    }
}
