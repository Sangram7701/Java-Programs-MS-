public class PatternInterview
{
	public static void main(String[] args)
	{
		int i,j,n=4,s;
		for(i=1;i<=n;i++)
		{
			if(i<n)
			{
				for(s=n-1;s<=i;s--)
				{
					System.out.print(" ");
				}
			}
			else
			{
				for(j=1;j<=i;j++)
				{
					System.out.print("1");
					
				}
			}	
			System.out.println();
		}
	}
}