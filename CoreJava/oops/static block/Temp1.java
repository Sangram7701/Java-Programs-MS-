class Temp
{
	static Demo d;
	static
	{
		System.out.println("Static block from Temp");
		d=new Demo();
	}
}

class Demo
{
	void show(int x)
	{
		System.out.println(x);
	}
}


class Temp1
{
	public static void main(String... s)
	{
		System.out.println("main from Temp1");
		Temp.d.show(10);
	}
}

/*Code Flow Explanation
Class Temp
class Temp
{
    static Demo d;
    static
    {
        System.out.println("Static block from Temp");
        d=new Demo();
    }
}


static Demo d; → yeh ek static reference variable hai jo class Demo ka object store karega.
Static variable class ke saath load hota hai, object ke saath nahi.

Static block → yeh tab execute hota hai jab class Temp first time memory me load hoti hai.

Static block ke andar:

"Static block from Temp" print hoga.

d = new Demo(); → Demo ka ek object banega aur d me assign hoga.

Class Demo
class Demo
{
    void show(int x)
    {
        System.out.println(x);
    }
}


Simple class hai, bas ek method show() jo integer print karega.

Koi static block nahi, toh jab tak iska object nahi banega tab tak yeh load nahi hoga.

Class Temp1 (Main Class)
class Temp1
{
    public static void main(String... s)
    {
        System.out.println("main from Temp1");
        Temp.d.show(10);
    }
}


Jab program start hota hai, sabse pehle Temp1 class load hoti hai, kyunki yaha main() method hai.

Pehli line print karegi:

main from Temp1


Temp.d.show(10); likhne ka matlab:

Temp class ka static variable d access kar rahe ho.

Lekin jaise hi Temp ka koi member access hota hai, Java pehle Temp class ko load karta hai.

Class load hote hi uska static block execute hoga:

Static block from Temp


Aur yaha d = new Demo(); execute ho jaayega.

Ab d me Demo ka object aa chuka hai, toh show(10) call hoga:

10

Final Output Order
main from Temp1
Static block from Temp
10

Important Points Samjhne Wale

Static variable → Class ke saath load hota hai, ek hi copy hoti hai.

Static block → Sirf ek baar execute hotta hai jab class first time load hoti hai.

Agar class ka koi static member use karoge, toh class load hoke static block chalega.

Is example me Temp tab load hoti hai jab Temp.d ka access hota hai.   */