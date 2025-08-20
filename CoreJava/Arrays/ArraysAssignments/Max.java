
import java.util.Scanner;

public class Max {
    // Function to find the maximum value in the array
    static int max(int x[]) {
        int max = x[0];
        for (int i = 1; i < x.length; i++) {
            if (x[i] > max)
                max = x[i];
        }
        return max;
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = max(arr);
        System.out.println("Maximum value in the array is: " + result);
        sc.close();
    }
}
