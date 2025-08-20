/*Code Concept

var in Java

Introduced in Java 10.

Type inference karta hai — compiler automatically variable ka type decide karega value ke basis par.

Rules:

Sirf local variables ke liye allowed hai (method, block ke andar).

Class-level variables ke liye allowed nahi hai.

Formal parameters (method ke parameters) me allowed nahi hai.

Variable ko declare karte hi initialize karna jaruri hai (kyunki type deduce karna hota hai).

Once type inferred ho gaya, wo fixed hota hai — type change nahi kar sakte.

Code Analysis*/




// var s = 10; // ❌ Error: var not allowed as class-level variable

public static void main(String... s)
{
    System.out.println("Enter the no");
    var days = new java.util.Scanner(System.in).nextInt(); // compiler infers days → int
    System.out.println(days);

    System.out.println("Enter the Name");
    var no = new java.util.Scanner(System.in).nextLine(); // compiler infers no → String
    System.out.println(no);

    byte b1 = 10;
    byte b2 = 20;
    var b3 = b1 + b2; // byte+byte → int (type promotion)
    System.out.println(b3);

    var s1 = new VarExample(); // s1 → VarExample type
    System.out.println(s1); // prints object's reference

    var ch = 10; // ch → int
    // ch = true; // ❌ type change not allowed (int ko boolean assign nahi kar sakte)

    var z = "hello"; // z → String
    var b = true;    // b → boolean

    System.out.println(ch);
    System.out.println(z);
    System.out.println(b);

    var a = 10; // int
    var c = 3;  // int
    var d = a / c; // int / int → int (no decimal, because both are int)
    System.out.println(d);
}




/*
Program Flow
Step-by-step:

User se number input liya jata hai → days me store hota hai (type int).

User se string input liya jata hai → no me store hota hai (type String).

b1 + b2 → byte + byte → promote to int → b3 type = int.

s1 → VarExample ka object banata hai → print kare to object ka reference address aayega.

ch type int, z type String, b type boolean → print hota hai.

a / c → integer division → output integer result.

Important Output Points

b1 + b2 → int type, kyunki Java me arithmetic operations me byte/short automatically int ban jaate hain.

d = a / c me integer division hota hai (decimal truncate ho jata hai).

System.out.println(s1); → object ka reference string print hota hai (class name + hashcode).

Sample Output (agar input 5 aur "Sangram" diya)
Enter the no
5
5
Enter the Name
Sangram
Sangram
30
VarExample@5e91993f
10
hello
true
3

Key Takeaways

var se type runtime pe nahi, compile time pe decide hota hai.

Once decide, type change nahi hota.

Class level & method parameter me allowed nahi.*/