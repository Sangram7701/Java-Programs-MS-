public class StarPattern6 {
    public static void main(String[] args) {
        int n = 5;

        // Upper Half (Inverted Triangle)
        for (int i = 0; i < n; i++) {
            // Print leading spaces
            for (int s = 0; s < i; s++) {
                System.out.print(" ");
            }

            // Print x's
            for (int j = i; j < n; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // Lower Half (Normal Triangle)
        for (int i = 1; i < n; i++) {
            // Print leading spaces
            for (int s = 0; s < n - i - 1; s++) {
                System.out.print(" ");
            }

            // Print x's
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
