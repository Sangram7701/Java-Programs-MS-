class Base1
{
	int x=50;
}

class Child1 extends Base1
{
	int y=20;
	void show()
	{
		System.out.println(y);
		System.out.println(super.x);
	}
	public static void main(String... s)
	{
		Child1 c1=new Child1();
		c1.show();
	}
}