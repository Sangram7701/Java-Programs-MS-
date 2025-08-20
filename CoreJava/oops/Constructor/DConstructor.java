
class DConstructor
{
    int x; // instance variable
    int y; // instance variable

    DConstructor() // default constructor (user-defined)
    {
        x = 10;
        y = 20;
    }

    void show()
    {
        System.out.println(x);
        System.out.println(y);
    }

    public static void main(String... s)
    {
        DConstructor d1 = new DConstructor();
        d1.show();

        DConstructor d2 = new DConstructor();
        d2.show();
    }
}



/*

Variable ka type
1. Instance Variables

int x; aur int y; instance variables hain.

Ye class ke andar declare hue hain but method/constructor ke bahar.

Instance variable ka feature:

Har object ka apna separate copy hota hai.

Value constructor ya direct initialization se assign hoti hai.

Jab tum new keyword se object banate ho, tab memory allocate hoti hai.

2. Static Variables (yahaan nahi hain)

Agar likha hota static int x;, to ye class-level variable hota jo sab objects ke liye common hota hai.

Memory sirf ek baar banti hai class load hone par.

3. Local Variables

Jo variables method/constructor ke andar declare hote hain, wo local hote hain.

Yahaan koi local variable nahi hai.

Constructor ka role

Yahan DConstructor() ek user-defined default constructor hai.

Jab bhi tum new DConstructor() likhte ho:

JVM object ke liye memory allocate karta hai.

Instance variables ko default value deta hai (0 for int).

Constructor call hota hai jo instance variables ko tumhare diye hue values (10, 20) set kar deta hai.

Agar tum constructor na banao to compiler apna default no-arg constructor provide karega jo sirf default values set karega.

Program Flow
Step 1:
DConstructor d1 = new DConstructor();


Memory allocate hoti hai for object d1.

Instance variables default values se shuru:

x = 0, y = 0


DConstructor() call hota hai:

x = 10
y = 20


Ab d1 ka data:

x = 10, y = 20

Step 2:
d1.show();


Output:

10
20

Step 3:
DConstructor d2 = new DConstructor();


New memory allocate hoti hai for d2 (separate from d1).

Instance variables default values:

x = 0, y = 0


Constructor call hota hai:

x = 10
y = 20

Step 4:
d2.show();


Output:

10
20

Final Output
10
20
10
20

Memory Concept (Important for Exam)

Instance variables → Object ke andar store hote hain (heap memory me).

Static variables → Class ke saath load hote hain (method area me), sab objects ke liye same.

Local variables → Method stack me bante hain, method ke khatam hote hi delete ho jaate hain.  */