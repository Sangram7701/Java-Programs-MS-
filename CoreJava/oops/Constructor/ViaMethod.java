class ViaMethod
{
    int x = this.getX(); // instance variable initialization

    int getX()
    {
        System.out.println(x);
        return 20;
    }

    ViaMethod()
    {
        //x = getX(); // commented out
        System.out.println(x);
    }

    public static void main(String... s)
    {
        new ViaMethod();
    }
}


/*
Concept Used
Instance Variable Initialization Order

Jab object banta hai:

Instance variables default value lete hain (int → 0).

Instance variable initializers execute hote hain top to bottom.

Constructor body execute hoti hai.

Yahan x = this.getX(); likha hai, to initialization ke waqt method call ho raha hai.

this.getX() execute hote waqt:

x abhi tak default value (0) rakhta hai, kyunki initialization abhi chal rahi hai.

getX() me System.out.println(x); likha hai, to pehle 0 print hoga.

Phir return 20; karega, jo x me assign ho jaayega.

Step-by-step Execution
Step 1:
java
Copy
Edit
new ViaMethod();
Object creation start → x ko default value 0 milti hai.

Ab x = this.getX(); execute hota hai:

getX() call hota hai.

System.out.println(x); → prints 0 (default value).

return 20; → x ko 20 assign hota hai.

Step 2: Constructor Runs
Ab ViaMethod() constructor execute hota hai.

Constructor me:

java
Copy
Edit
System.out.println(x);
x ab 20 hai, so prints 20.

Final Output
Copy
Edit
0
20
Execution Table
Step	Action	Value of x	Output
1	Default init	0	—
2	this.getX() called	0 → set to 20	prints 0
3	Constructor runs	20	prints 20

Important Points
Instance variable initialization me agar method call hota hai, us method me variable ka value abhi default hota hai (kyunki assignment abhi complete nahi hua hota).

this.getX() ka call object creation ke dauran hota hai, constructor se pehle.

Agar constructor me x = getX(); hota, to dono jagah ka output alag hota. */