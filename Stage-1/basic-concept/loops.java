public class loops {
    public static void main(String[] args) {
        // for loop
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }
        System.err.println("End for Loop");

        // while loop
        int j = 0;
        while (j < 5) {
            System.out.println(j);
            j++;
        }
        System.err.println("End while Loop");

        // do-while loop
        int k = 0;
        do {
            System.out.println(k);
            k++;
        } while (k < 5);

        System.err.println("End do while Loop");
        // for-each loop (for arrays/collections)
        int[] numbers = {1, 2, 3, 4, 5};
        for (int num : numbers) {
            System.out.println(num);
        }
        System.err.println("End for-each Loop");

    }
}
