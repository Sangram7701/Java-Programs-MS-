public class EndsWith
{
	public static void main(String[] args)
	{
		String str = new String("This is really not immutable");
		boolean retValue;
		
		retValue = str.endsWith("immutable");
		System.out.println("Retrned vale is : "+retValue);
		
		retValue = str.endsWith("e");
		System.out.println("Retrned vale is : "+retValue);
	}
}