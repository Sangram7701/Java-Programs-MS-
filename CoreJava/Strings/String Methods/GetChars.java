 class GetChars
{
	public static void main(String[] args)
	{
		String str1 = new String("Welcome to Tutorials of string");
		char[] str2 = new char[7];
		char c[] = str1.toCharArray();
		
		try
		{
			str1.getChars(2,9,str2,0);
			System.out.print("Copied value = ");
			for(int i=0;i<str2.length;i++)
			{
				System.out.print(str2[i]);
				System.out.println("");
				
			}
			for(int i=0;i<c.length;i++)
			{
				System.out.print(c[i]);
			}
		}catch(Exception ex)
		{
			System.out.println("Raised expression...");
		}
	}
		
}
