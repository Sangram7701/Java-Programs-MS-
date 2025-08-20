class MyThis
{
	int x=100;
	
	void get(MyThis this,int x)
	{
		System.out.println(this+"get");
		System.out.println(this.x);
		System.out.println(x);
	}
	
	public static void main(String... s)
	{
		MyThis mt=new MyThis();
		System.out.println(mt+"main");
		mt.get(300);
	}
}


/*Step 1: Program start

Java execution main() method se start hoti hai.

Pehla kaam: MyThis mt = new MyThis();

new MyThis() ka matlab hai ki heap memory me ek naya object create hoga jisme:

Instance variable x ka value 100 store hoga.

Object ke saath har instance method ka reference hota hai, lekin wo memory share hoti hai (har object ke liye alag method copy nahi hoti).

mt reference variable stack memory me banta hai, jo heap me stored object ka address rakhta hai.

Step 2: Pehla print
System.out.println(mt + " main");


mt print karne se internally toString() call hota hai (default version from Object class), jo class name + @ + hashcode deta hai.

Output kuch aisa hoga:

MyThis@6d06d69c main

Step 3: Method call
mt.get(300);


Normal Java syntax me mt.get(300) likhte hain, lekin compiler usko is form me treat karta hai:

get(mt, 300);


Kyunki method signature hai:

void get(MyThis this, int x)


Matlab first parameter automatic this ke naam se pass hota hai, jo current object ka reference hai (yaha mt).

x parameter me 300 pass hoga.

Step 4: Method execution

Method get ke andar:

System.out.println(this + " get");

this me mt ka address hai (same jo main me print hua tha).

Output:

MyThis@6d06d69c get


System.out.println(this.x);

this.x ka matlab hai instance variable x jo object me store hai = 100.

Output:

100


System.out.println(x);

Ye x local parameter hai, jo method call ke waqt pass hua tha (300).

Output:

300

Step 5: Final Output Order

Maan lo object ka address MyThis@6d06d69c hai, to poora output hoga:

MyThis@6d06d69c main
MyThis@6d06d69c get
100
300

Object ke andar kya hoga?

Jab object bana (new MyThis()):

Heap memory me:

x = 100


Method ka code alag Method Area me store hota hai (jitne bhi objects banenge wo share karenge).

Reference variable mt stack me hoga, jo heap ke object ka address rakhega.

Important Point

MyThis this likhna unusual hai, kyunki normally Java compiler this ko automatic pass karta hai.

Yaha humne explicitly method signature me likh diya, jo Java 8+ me allowed hai (receiver parameter) for clarity in some cases. */