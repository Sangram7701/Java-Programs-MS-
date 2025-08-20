class PConstructor
{
    int x; // instance variable
    int y; // instance variable

    PConstructor(int x, int y) // parameterized constructor
    {
        this.x = x;
        this.y = y;
    }

    void show()
    {
        System.out.println(x);
        System.out.println(y);
    }

    public static void main(String... s)
    {
        PConstructor d1 = new PConstructor(10, 20);
        d1.show();

        PConstructor d2 = new PConstructor(100, 200);
        d2.show();
    }
}




/*
Variable Type
int x; int y; → Instance Variables

Har object ke liye alag copy banti hai.

Heap memory me store hote hain.

Constructor inki values set karta hai.

Constructor Type
Parameterized Constructor

Parameters (int x, int y) leke object ke instance variables initialize karta hai.

this.x = x; ka matlab:

this.x → current object ka instance variable.

x → constructor ka parameter.

Program Flow
Step 1:

PConstructor d1 = new PConstructor(10, 20);
Memory allocate hoti hai for object d1 (x=0, y=0 default).

Parameterized constructor call hota hai:


this.x = 10;
this.y = 20;
Ab d1 me:

ini

x = 10
y = 20
Step 2:


d1.show();
Output:

Copy
Edit
10
20
Step 3:

PConstructor d2 = new PConstructor(100, 200);
Memory allocate hoti hai for object d2 (x=0, y=0 default).

Constructor call hota hai:

ini
Copy
Edit
this.x = 100;
this.y = 200;
Ab d2 me:

ini
Copy
Edit
x = 100
y = 200
Step 4:

d2.show();
Output:


100
200
Final Output

10
20
100
200
Key Points
Instance variables → Har object ke liye separate memory.

Parameterized constructor → Object banate waqt values set karta hai.

this keyword → Instance variable aur parameter me same name hone par differentiate karta hai.   */