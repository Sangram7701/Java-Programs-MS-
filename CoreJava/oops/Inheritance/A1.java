//MULTILEVEL INHERITANCE
class A1
{
    void showA1()
	{
		System.out.println("Class A1 method");
	}
}
class B extends A1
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
		A1 obj1 = new A1();
		obj1.showA1();
		//obj1.showB();
		//obj1.showC();
		System.out.println("--------------------------------");
		
		B obj2 = new B();
		obj2.showA1();
		obj2.showB();
		//obj2.showC();
		System.out.println("--------------------------------");
		
		C obj3 = new C();
		obj3.showA1();
		obj3.showB();
		obj3.showC();
	}
}
