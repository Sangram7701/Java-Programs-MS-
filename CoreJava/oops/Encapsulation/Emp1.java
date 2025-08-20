class Emp1
{
	static String cname="TCS";
	String name;
	int salary;
	void get(String s1,int s2)
	{
		name=s1;
		salary=s2;
	}
	void show()
	{
		System.out.println(name);
		System.out.println(salary);
		System.out.println(cname);
	}
	static int add(int a,int b)
	{
		return a+b;
	}
	public static void main(String... s)
	{
		Emp1 e1=new Emp1();
		
		System.out.println(e1); //printing reference id
		e1.name="lalu";
		System.out.println(e1.name);
		Emp1 e2=e1; //copy reference Id
		
		System.out.println(e2);
		e2.name="bhalu";
		System.out.println(e1.name);
	}
}




/*
class Emp1
{
	static String cname="TCS";  // Static variable (class level)
	String name;                // Instance variable
	int salary;                 // Instance variable

	void get(String s1,int s2)  // Instance method
	{
		name=s1;
		salary=s2;
	}

	void show() // Instance method
	{
		System.out.println(name);
		System.out.println(salary);
		System.out.println(cname);
	}

	static int add(int a,int b) // Static method
	{
		return a+b;
	}

	public static void main(String... s)
	{
		Emp1 e1=new Emp1();
		
		System.out.println(e1); // Prints reference ID (hashcode)
		e1.name="lalu";         // Sets e1.name = "lalu"
		System.out.println(e1.name); // Prints "lalu"

		Emp1 e2=e1;             // e2 points to SAME object as e1 (reference copy)
		
		System.out.println(e2); // Same reference ID as e1
		e2.name="bhalu";        // Changes name for the SAME object
		System.out.println(e1.name); // Prints "bhalu"
	}
}
Step-by-step Execution
Static Variable

cname ek static variable hai jo class ke level par memory me load hota hai sirf ek baar jab class load hoti hai.

Har object ke liye cname ka same value hota hai.

Object Creation

java
Copy
Edit
Emp1 e1 = new Emp1();
new Emp1() heap me ek naya object banata hai.

e1 stack me ek reference variable hai jo us object ka address store karta hai.

Printing e1

java
Copy
Edit
System.out.println(e1);
Reference print karte waqt Java internally toString() method call karta hai, jo default me "ClassName@Hashcode" return karta hai.

Setting Instance Variable

java
Copy
Edit
e1.name = "lalu";
Object ke name field me "lalu" store hota hai.

Reference Copy

java
Copy
Edit
Emp1 e2 = e1;
No new object created.

e2 ab same address point karega jo e1 kar raha hai.

Printing e2

java
Copy
Edit
System.out.println(e2);
Same hashcode print hoga jo e1 ka tha, kyunki dono ek hi object ko point kar rahe hain.

Changing via e2

java
Copy
Edit
e2.name = "bhalu";
Object ka name change ho jata hai.

Kyunki e1 aur e2 same object point kar rahe hain, e1.name bhi "bhalu" ho jata hai.

Output

kotlin
Copy
Edit
Emp1@<hashcode>   // e1 reference
lalu              // e1.name
Emp1@<samehash>   // e2 reference
bhalu             // e1.name after e2 change
Important Concepts
Instance Variables → Har object ka apna hota hai, heap me store hota hai.

Static Variables → Class level par hote hain, ek hi copy sab objects ke liye.

Reference Variables → Stack me store hote hain aur object ka address rakhte hain.

Reference Copy → Naya object nahi banta, dono variables same object ko point karte hain.   */

