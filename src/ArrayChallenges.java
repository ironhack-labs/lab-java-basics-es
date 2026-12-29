public class ArrayChallenges {

    /**
     * Returns the difference between the largest and smallest values of the array.
     * The array must have at least 1 element.
     */
    public static int difference(int[] numbers) {
        if (numbers == null || numbers.length < 1) {
            throw new IllegalArgumentException("The array must have at least 1 element");
        }

        int min = numbers[0];
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        return max - min;
    }

    /**
     * Prints the smallest and second smallest elements of the array.
     * The array must have at least 2 elements. Duplicates count as separate
     * elements, so {1, 1, 5} prints 1 and 1.
     */
    public static void printSmallestTwo(int[] numbers) {
        if (numbers == null || numbers.length < 2) {
            throw new IllegalArgumentException("The array must have at least 2 elements");
        }

        int smallest = Math.min(numbers[0], numbers[1]);
        int secondSmallest = Math.max(numbers[0], numbers[1]);

        for (int i = 2; i < numbers.length; i++) {
            if (numbers[i] < smallest) {
                secondSmallest = smallest;
                smallest = numbers[i];
            } else if (numbers[i] < secondSmallest) {
                secondSmallest = numbers[i];
            }
        }

        System.out.println("Smallest: " + smallest);
        System.out.println("Second smallest: " + secondSmallest);
    }
}
