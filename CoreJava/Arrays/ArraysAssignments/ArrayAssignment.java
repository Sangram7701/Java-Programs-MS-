public class ArrayAssignment {

    // Method to find the maximum value in an array
    public static int max(int x[]) {
        int max = x[0];
        for (int i = 1; i < x.length; i++) {
            if (x[i] > max) {
                max = x[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {10, 25, 30, 5, 15}; // Example array
        int maxValue = max(arr);
        System.out.println("Maximum value in the array is: " + maxValue);
    }
}
