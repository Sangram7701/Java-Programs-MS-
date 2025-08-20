//HIERARICHAL INHERITANCE
class A2
{
    void showA2()
	{
		System.out.println("Class A2 method");
	}
}
class B extends A2
{
	void showB()
	{
		System.out.println("Class B method");
	}
}
class C extends B
{
	void showC()
	{
		System.out.println("Class C method");
	}
	public static void main(String[] args)
	{
		A2 obj1 = new A2();
		obj1.showA2();
		//obj1.showB();
		//obj1.showC();
		System.out.println("HELLO--------------------------------");
		
		B obj2 = new B();
		obj2.showA2();
		obj2.showB();
		//obj2.showC();
		System.out.println("EVERYONE--------------------------------");
		
		C obj3 = new C();
		obj3.showA2();
		//obj3.showB();
		obj3.showC();
	}
}
