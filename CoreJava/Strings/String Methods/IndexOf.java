public class IndexOf
{
	public static void main(String[] args)
	{
		String str = new String("Welcome to Tutorials");
		String subString1 = new String("Tutorials");
		String subString2 = new String("subTutorials");
		
		System.out.print("Found Index :");
		System.out.println(str.indexOf('o'));//4
		
		System.out.print("Found Index :");
		System.out.println(str.indexOf('o',5));  //9
		
		System.out.print("Found Index :");
		System.out.println(str.indexOf(subString1));
		
		System.out.print("Found Index :");
		System.out.println(str.indexOf(subString1,15));
		
		System.out.print("Found Index :");
		System.out.println(str.indexOf(subString2));
		
	}
}

