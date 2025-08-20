public class Trim1
{
	public static void main(String[] args)
	{
		String str = new String("Welcome to Tutorials of String");
		System.out.println(str);
		System.out.println("Before trim"+str.length());
		System.out.println("Returned value : ");
		String z = str.trim();
		System.out.println(z);
		System.out.println("after trim"+z.length()) ;
	}
}