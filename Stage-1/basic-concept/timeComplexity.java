public class timeComplexity {

    // Recursive Fibonacci method must be outside main
    static int fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        int[] array = {12, 55, 67, 94, 22};

        // O(1) Constant time
        int first = array[0];
        System.out.println("First element: " + first);

        // O(n) Linear time
        System.out.println("Array elements:");
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }

        int n = array.length;

        // O(n^2) Quadratic time (example operation: print pair sums)
        System.out.println("Sum of pairs:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println(array[i] + " + " + array[j] + " = " + (array[i] + array[j]));
            }
        }

        // O(log n) Logarithmic time (Binary Search)
        int key = 67;
        int left = 0, right = n - 1;
        boolean found = false;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (array[mid] == key) {
                found = true;
                break;
            } else if (array[mid] > key) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        System.out.println("Key " + key + (found ? " found" : " not found") + " in array.");

        // O(2^n) Exponential (Recursive Fibonacci)
        int fibNumber = 5;
        System.out.println("Fibonacci of " + fibNumber + " is " + fib(fibNumber));
    }
}
