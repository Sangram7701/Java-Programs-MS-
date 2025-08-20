public class StarPattern5 {
    public static void main(String[] args) {
        int n = 5;

        // Increasing part (upper half)
        for (int i = 1; i <= n; i++) {
            // Print spaces
            for (int s = i; s < n; s++) {
                System.out.print("  ");
            }

            // Print stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // Decreasing part (lower half)
        for (int i = n - 1; i >= 1; i--) {
            // Print spaces
            for (int s = i; s < n; s++) {
                System.out.print("  ");
            }

            // Print stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
