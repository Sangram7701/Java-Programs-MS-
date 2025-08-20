public class AssignmentPattern2 {
    public static void main(String[] args) 
	{
        int n = 8; 

        for (int i = 0; i < n; i++) 
		{
            // Print leading spaces
            for (int space = 0; space < i; space++) {
                System.out.print("  ");
            }

            // Print increasing numbers
            for (int j = 1; j <= n - i; j++) {
                System.out.print(j + " ");
            }

            // numbers  decrease print karna
            for (int j = n - i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }

            // Move to next line
            System.out.println();
        }
	
}