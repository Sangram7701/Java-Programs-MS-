class CopyConstructor
{
	int x;
	int y;
	CopyConstructor(int x,int y)
	{
		this.x=x;
		this.y=y;
	}
	
	CopyConstructor(CopyConstructor z)
	{
		this.x=z.x;
		this.y=z.y;
	}
	
	void show()
	{
		System.out.println(x);
		System.out.println(y);
	}
	
	public static void main(String... s)
	{
		CopyConstructor c1=new CopyConstructor(10,20);
		c1.show();
		
		CopyConstructor c2=new CopyConstructor(c1);
		c2.show();
	}
}






/*
Concept Used :

Parameterized Constructor – Normal constructor jo arguments leke object ka data initialize karta hai.

Copy Constructor – Aisa constructor jo ek object ke values doosre object me copy kar deta hai.

Syntax: ClassName(ClassName obj)

Yahan CopyConstructor(CopyConstructor z) same class ka object z leta hai aur uske values copy karta hai.

this.x & this.y – Current object ke instance variables ko refer karte hain.

Program Flow
Step 1:
CopyConstructor c1 = new CopyConstructor(10, 20);


Ye parameterized constructor call karega:

this.x = x;  // this.x = 10
this.y = y;  // this.y = 20


Ab c1 ke andar:

x = 10
y = 20

Step 2:
c1.show();


Method show() call hota hai:

System.out.println(x);  // prints 10
System.out.println(y);  // prints 20


Output:

10
20

Step 3:
CopyConstructor c2 = new CopyConstructor(c1);


Ye copy constructor call karega:

this.x = z.x;  // this.x = c1.x = 10
this.y = z.y;  // this.y = c1.y = 20


Ab c2 ke andar bhi:

x = 10
y = 20

Step 4:
c2.show();


Method show() call hota hai:

System.out.println(x);  // prints 10
System.out.println(y);  // prints 20


Output:

10
20

Final Output
10
20
10
20    */