public class Intern
{
	public static void main(String[] args)
	{
		String str1 = new String("Welcome to Tutorials");
		String str2 = new String("WELCOME TO TUTORIALS OF STRING");
		
		System.out.print("Canonical representation : ");
		System.out.println(str1.intern());
		
		System.out.print("Canonical representation : ");
		System.out.println(str2.intern());
	}
}