public class Split
{
	public static void main(String[] args)
	{
		String str = new String("Welcome-to-Tutorials-of String");
		// String str = new String(Welcome to Tutorials of String);
		
		System.out.println("Return value : ");
		String s[] = str.split("-",2);
		for(int i=0;i<s.length;i++)
		{
			System.out.println(s[i]);
		}
		
		System.out.println("");
		s = str.split("-",3);
		System.out.println("Returned value : ");
		
		for(int i=0;i<s.length;i++)
		{
			System.out.println(s[i]);
		}
		System.out.println("");
		s = str.split("-",0);
		System.out.println("Returned value : ");
		
		for(int i=0;i<s.length;i++)
		{
			System.out.println(s[i]);
		}
		System.out.println("");
		s = str.split("-");
		System.out.println("Returned value : ");
		
		for(int i=0;i<s.length;i++)
		{
			System.out.println(s[i]);
		}
	}
}

