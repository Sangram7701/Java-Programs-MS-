public class AssPattern6 {
    public static void main(String[] args) {
        int rows = 7;  

        for (int i = 0; i < rows; i++) {
            int number = 1;
            for (int j = 0; j <= i; j++) {
				if(digit[number]==2)
				{
					System.out.print(" ");
				}
                System.out.print(number + " ");
               
                number = number * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }
}