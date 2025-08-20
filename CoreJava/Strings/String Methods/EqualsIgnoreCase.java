public class EqualsIgnoreCase
{
	public static void main(String[] args)
	{
		String str1 = new String("This is really not immutable!!");
		String str2 = str1;
		String str3 = new String("This is really not immutable!!");
		String str4 = new String("This IS REALLY NOT IMMUTABLE!!");
		boolean retValue;
		
		retValue = str1.equals(str2);
		System.out.println("Returned value is: "+retValue);
		
		retValue = str1.equals(str3);
		System.out.println("Returned value is: "+retValue);
		
		retValue = str1.equals(str4);
		System.out.println("Returned value is: "+retValue);
	}
}