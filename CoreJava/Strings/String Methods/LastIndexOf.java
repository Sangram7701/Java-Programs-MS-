public class LastIndexOf
{
	public static void main(String[] args)
	{
		String str = new String("Welcome to Tutorials");
		String subString1 = new String("Tutorials");
		String subString2 = new String("subTutorials");
		
		System.out.print("Found Last Index :");
		System.out.println(str.lastIndexOf('o'));//14
		
		System.out.print("Found Last Index :");
		System.out.println(str.lastIndexOf('o',10));  //
		
		System.out.print("Found Last Index :");
		System.out.println(str.lastIndexOf(subString1));
		
		System.out.print("Found Last Index :");
		System.out.println(str.lastIndexOf(subString1,15));
		
		System.out.print("Found Last Index :");
		System.out.println(str.lastIndexOf(subString2));
		
	}
}

