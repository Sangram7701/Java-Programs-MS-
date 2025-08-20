class BlankFinalVariable
{
	final int x=getX();
	
	int getX()
	{
		System.out.println(x+" via get function");
		return 10;
	}
	BlankFinalVariable()
	{
		//x=0;  // (this line is inserted by the compiler)
		//x=getX();
		System.out.println(this.x+" via constructor");
	}
	
	public static void main(String... s)
	{
		new BlankFinalVariable();
	}
}

/*Step 1: Program start

Execution main() se shuru hota hai.

new BlankFinalVariable();


Object creation start hota hai → sabse pehle instance variables ka initialization hota hai (constructor se pehle).

Step 2: Instance variable initialization

Tumne likha hai:

final int x = getX();


Matlab x ko initialize karna hai, lekin value getX() method se aayegi.

Ab dikkat: Jab getX() call hota hai, us time pe x ka initialization chal raha hai, lekin x abhi value set nahi hua (default value bhi nahi milegi kyunki final hai, lekin compiler logically treat karta hai ki abhi object ban raha hai).

Step 3: getX() method call

Jab getX() call hota hai, andar likha hai:

System.out.println(x + " via get function");


Abhi x ka initialization complete nahi hua → iska default value 0 print hota hai.

Output:

0 via get function


getX() return karta hai 10.

Ab x ko permanently assign ho gaya 10 (final variable, so ek baar hi assign ho sakta hai).

Step 4: Constructor call

Ab constructor BlankFinalVariable() run hota hai:

System.out.println(this.x + " via constructor");


Yaha x already initialize ho chuka hai 10.

Output:

10 via constructor

Step 5: Final Output order
0 via get function
10 via constructor

Important points about final variable yaha:

Final instance variable ko object creation ke time pe ek hi baar initialize karna hota hai — chahe direct value do, chahe method call se do, ya constructor se do.

Yaha getX() method call hota hai jab x ka initialization chal raha hota hai, isliye System.out.println(x) ke time x ka value abhi set nahi hua tha → 0 print hota hai.

x = 10 hone ke baad constructor me x ki final value use hoti hai.   */