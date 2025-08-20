class MyThis1
{
	int x=10;
	
	void get(int x,MyThis1 z)
	{
		System.out.println(x);
		System.out.println(z.x);
	}
	
	public static void main(String s[])
	{
		MyThis1 mt=new MyThis1();
		System.out.println(mt.x);
		mt.get(20,mt);
	}
}

/*Step 1: Program start

Execution main() method se start hota hai.

Step 2: Object creation
MyThis1 mt = new MyThis1();


new MyThis1() heap memory me ek naya object banata hai.

Object ke andar:

x = 10


Reference variable mt stack memory me banta hai, jo object ka address rakhta hai.

Step 3: Pehla print
System.out.println(mt.x);


mt.x ka matlab hai object ke andar ka instance variable x.

Value = 10.

Output:

10

Step 4: Method call
mt.get(20, mt);


Method get ke andar:

x (first parameter) = 20 → local variable

z (second parameter) = mt → same object ka reference

Step 5: Method execution

Inside get(int x, MyThis1 z):

System.out.println(x);

Yaha x local parameter hai = 20.

Output:

20


System.out.println(z.x);

z ka reference same object ko point kar raha hai jisme x = 10 hai.

Output:

10

Step 6: Final Output Order
10
20
10

Memory me kya hua

Heap memory:

Object-1:
    x = 10


Stack memory (main method):

mt → Object-1 ka address


Stack memory (get method call ke waqt):

x (local) = 20
z = Object-1 ka address  */