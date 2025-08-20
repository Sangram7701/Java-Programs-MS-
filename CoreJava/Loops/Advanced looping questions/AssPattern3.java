class AssPattern3
{
	public static void main(String[] args)
	{
		int n=8;
		
		for(int i=1;i<=8;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(j+" ");
			}
			for(int s=1;s<2*(n-i)-1;s++)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
}