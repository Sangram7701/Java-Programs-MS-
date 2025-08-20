class StaticC
{
	static int x;
	static
	{
		System.out.println("static block");
		x=new java .util.Scanner(System.in).nextInt();
	}
}


class StaticTest1
{
	public static void main(String s[])
	{
		System.out.println("main from StaticTest1");
		System.out.println(StaticC.x);
		
		System.out.println("after static block from StaticTest1");
	}
}

class StaticTest2
{
	public static void main(String s[])
	{
		System.out.println("main from StaticTest2");
		System.out.println(StaticC.x);
		System.out.println("after static block from StaticTest2");
	}
}

/*Code Flow
Class StaticC
class StaticC
{
    static int x;
    static
    {
        System.out.println("static block");
        x = new java.util.Scanner(System.in).nextInt();
    }
}


static int x → Static variable, ek hi copy hogi.

Static block → Class load hone par ek baar execute hoga.

Static block ke andar:

"static block" print karega.

User se ek integer input lega aur x me store karega.

Class StaticTest1
class StaticTest1
{
    public static void main(String s[])
    {
        System.out.println("main from StaticTest1");
        System.out.println(StaticC.x);
        System.out.println("after static block from StaticTest1");
    }
}


Run scenario:

Sabse pehle "main from StaticTest1" print hoga.

Jab StaticC.x access hota hai:

StaticC class load hogi.

Static block chalega:

static block


(yaha tum ek number enter karoge, maan lo 5)

x = 5

Ab System.out.println(StaticC.x); → print karega:

5


Last me:

after static block from StaticTest1


Output example (input: 5)

main from StaticTest1
static block
5
after static block from StaticTest1

Class StaticTest2
class StaticTest2
{
    public static void main(String s[])
    {
        System.out.println("main from StaticTest2");
        System.out.println(StaticC.x);
        System.out.println("after static block from StaticTest2");
    }
}


Run scenario:

Agar tum StaticTest2 ka main directly run karte ho (fresh JVM start hoga):

"main from StaticTest2" print hoga.

StaticC.x access hote hi class StaticC load hogi, static block chalega, user se input lega, aur value print karega.

Lekin agar tum StaticTest2 ka main same JVM execution me chalate ho jisme pehle StaticTest1 run hua tha, toh:

StaticC class pehle se load ho chuki hogi, static block dobara nahi chalega.

Direct x ki value print hogi jo pehle assign hui thi.

Important Concept

Static block sirf ek baar execute hota hai jab class first time load hoti hai.

JVM process restart hone par class fir se load hoti hai.

Ek hi JVM me agar multiple classes StaticC ka use karein, toh static block sirf pehli baar chalega.  */