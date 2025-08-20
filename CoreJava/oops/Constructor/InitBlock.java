class InitBlock
{
    int x;

    // Instance Initialization Block (IIB)
    {
        this.x = 10;
        System.out.println("Init Block");
    }

    InitBlock()
    {
        System.out.println("default");
        System.out.println(x);
    }

    InitBlock(int y)
    {
        System.out.println(x + y);
    }

    public static void main(String... s)
    {
        new InitBlock();
        new InitBlock(10);
    }
}




/*
Concept: Instance Initialization Block (IIB)
IIB { ... } ek special block hai jo constructor se pehle run hota hai jab bhi object banega.

IIB ka use:

Common initialization code likhne ke liye jo har constructor me run hona chahiye.

Execution order jab object banate ho:

Instance variables default value lete hain.

Instance initialization block (IIB) execute hota hai.

Constructor execute hota hai.

Program Flow
Step 1:
java
Copy
Edit
new InitBlock();
Object banane ke liye memory allocate hoti hai (x ka default value 0).

IIB run hota hai:

java
Copy
Edit
this.x = 10;           // x ko 10 set karta hai
System.out.println("Init Block");
Output:

scss
Copy
Edit
Init Block
Ab InitBlock() constructor run hota hai:

java
Copy
Edit
System.out.println("default");
System.out.println(x); // prints 10
Output:

cpp
Copy
Edit
default
10
Step 2:
java
Copy
Edit
new InitBlock(10);
Naya object banega → memory allocate hogi (x = 0).

IIB run hoga:

makefile
Copy
Edit
x = 10;
Output: Init Block
Ab InitBlock(int y) constructor run hoga:

java
Copy
Edit
System.out.println(x + y); // 10 + 10 = 20
Output:

20
Final Output
scss

Init Block
default
10
Init Block
20
Execution Summary Table
Step	Action	Value of x	Output
1	IIB in first object	10	Init Block
2	default constructor	10	default → 10
3	IIB in second object	10	Init Block
4	parameterized constructor	10	20

Important Points
Har object creation me IIB run hota hai, chahe kaunsa bhi constructor call ho.

IIB constructor ke code se pehle execute hota hai.

Tum this.x = 10; IIB me likh ke sab constructors me x ko initialize kara sakte ho bina repeat kiye.*/

