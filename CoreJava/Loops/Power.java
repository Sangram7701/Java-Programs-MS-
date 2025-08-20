import java.util.Scanner;

class Power
{
	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the base number : ");
		int base = sc.nextInt();
		System.out.print("Enter the exponent number : ");
		int exp = sc.nextInt();
		
		int result=1;
		for(int i=0;i<exp;i++)
		{
		
			result*=base;
		
		}
		System.out.println(base + " raised to power " + exp + " is: " + result);		
		
	}
}