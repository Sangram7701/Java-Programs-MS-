class B1
{
	final int x;
	B1(int z)
	{
		//x=0;
		//System.out.println(x);  //error
		x=z;
		System.out.println(x);
	}
	public static void main(String[] args)
	{
		B1 b = new B1(20);
		//b.x=6000;
		B1 b2=new B1(200);
		
	}
}