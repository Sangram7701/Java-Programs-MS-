import java.util.Scanner;

class SwapTwoNumber
{
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the first number : ");
		int a =5;
		
		System.out.println("Enter the second number : ");
		int b = 10;
		
		System.out.println("Values before swapping : a = " + a + ",b = " + b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("Values after swapping : a = " + a + ",b = " + b);
	
	}
}