class MyGc
{
	int x = 12;
	public void finalize()throws Throwable
	{
		System.out.println("Finalize method");
	}
}