public class StartsWith
{
	public static void main(String[] args)
	{
		String str = new String("Welcome to Tutorials of String");
		
		System.out.println("Returned value : ");
		System.out.println(str.startsWith("Welcome"));
		
		System.out.println("Returned value : ");
		System.out.println(str.startsWith("Tutorials"));
		
		System.out.println("Returned value : ");
		System.out.println(str.startsWith("Tutorials",11));
	}
}

