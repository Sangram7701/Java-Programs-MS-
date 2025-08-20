class ConstructorChain
{
	ConstructorChain()
	{
		this(10);
		System.out.println("default");
	}
	
	ConstructorChain(int x)
	{
		this(10,20);
		System.out.println(x);
	}
	
	ConstructorChain(int x,int y)
	{
		System.out.println(x+y);
	}
	
	public static void main(String... s)
	{
		 new ConstructorChain();
		//new ConstructorChain(10);
		//new ConstructorChain(10,30);
	}
}









/*Code Overview
class ConstructorChain
{
    ConstructorChain() // 1st constructor - no parameter
    {
        this(10); // yaha se call ho raha hai 2nd constructor
        System.out.println("default");
    }
    
    ConstructorChain(int x) // 2nd constructor - 1 parameter
    {
        this(10,20); // yaha se call ho raha hai 3rd constructor
        System.out.println(x);
    }
    
    ConstructorChain(int x,int y) // 3rd constructor - 2 parameters
    {
        System.out.println(x+y);
    }
    
    public static void main(String... s)
    {
        new ConstructorChain();
        //new ConstructorChain(10);
        //new ConstructorChain(10,30);
    }
}

Concept Used

Constructor Overloading

Same class ke andar multiple constructors hain different parameter lists ke saath.

Yahan teen constructors hain:

ConstructorChain()

ConstructorChain(int x)

ConstructorChain(int x, int y)

Isko overloading kehte hain.

Overriding nahi ho rahi kyunki overriding tab hoti hai jab child class apne parent class ke method/constructor ka apna version banata hai.
→ Aur Java me constructors overridden nahi hote, sirf overloaded hote hain.

Constructor Chaining

Ek constructor se doosre constructor ko call karna this(...) keyword se hota hai.

Yahan:

ConstructorChain() → calls → ConstructorChain(int x)

ConstructorChain(int x) → calls → ConstructorChain(int x, int y)

this(...) ka rule

this(...) hamesha constructor ke first statement me likhna hota hai.

Iska kaam hai same class ke doosre constructor ko call karna.

Program Flow (Step-by-step Execution)
Jab tum new ConstructorChain() likhte ho:

JVM no-parameter constructor ConstructorChain() ko call karega.

Iske andar pehli line me likha hai:

this(10);


Matlab ab 1-parameter wala constructor ConstructorChain(int x) call hoga.

Ab ConstructorChain(int x) chalta hai:

Iske andar pehli line hai:

this(10, 20);


Matlab ab 2-parameter wala constructor ConstructorChain(int x, int y) call hoga.

Ab ConstructorChain(int x, int y) chalta hai:

Isme sirf ek line hai:

System.out.println(x + y);


Yani output hoga:

30


Ye constructor khatam hota hai, control wapas ConstructorChain(int x) me aata hai.

Wapas ConstructorChain(int x) me:

Ab bachi hui line execute hoti hai:

System.out.println(x);


Yani output hoga:

10


Ye constructor khatam hota hai, control wapas ConstructorChain() me aata hai.

Wapas ConstructorChain() me:

Ab bachi hui line execute hoti hai:

System.out.println("default");


Yani output hoga:

default


Program khatam.

Final Output:
30
10
default
*/