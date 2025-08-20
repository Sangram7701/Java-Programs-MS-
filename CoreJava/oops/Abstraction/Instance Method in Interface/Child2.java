interface My
{
	static void show()
	{
		System.out.println("my");
	}
}


/*---------------------------------*/
class Child2 implements My
{
	public static void main(String... s)
	{
		My.show();
	}
}