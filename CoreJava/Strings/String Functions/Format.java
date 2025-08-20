class Format
{
	public static void main(String[] args)
	{
		float floatVar = 2.4f;
		int intVar = 10;
		String stringVar = "HINDUSTAN";
		System.out.printf("The vale of float variable is = %f, the value of integer variable is = %d, and the value of string variable is =%s", floatVar, intVar, stringVar);
		
		String fs = String.format("The vale of float variable is = %f, the value of integer variable is = %d, and the value of string variable is =%s", floatVar, intVar, stringVar);
		System.out.println(" ");
		System.out.println(fs);
	}
}