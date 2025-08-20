import java.lang.reflect.*;
import java.awt.*;

class SampleModifier
{
    public static void printModifier(Object o) throws Exception
    {
        // Class ka reference lena (example yaha java.awt.Graphics ka liya hai)
        Class c = Class.forName("java.awt.Graphics");

        // Class ke modifiers nikalna
        int m = c.getModifiers();

        // Check karna ki class kaunsi type ki hai
        if (Modifier.isPublic(m))
            System.out.println("Public");
        if (Modifier.isFinal(m))
            System.out.println("Final");
        if (Modifier.isAbstract(m))
            System.out.println("Abstract");
    }

    public static void main(String s[]) throws Exception
    {
        String a = new String("aaaa");
        printModifier(a);
    }
}

/*Program Flow (Hinglish me):

Program start hota hai main() method se.

String a = new String("aaaa");
printModifier(a);


Ek String object a banaya jata hai.

printModifier(a) method call hota hai.

printModifier(Object o) method ke andar jaate hain.

Class c = Class.forName("java.awt.Graphics");


Yaha java.awt.Graphics class ka Class object lete hain.

Matlab hum manually bol rahe hain ki mujhe Graphics class ka info chahiye.

Modifiers nikalna:

int m = c.getModifiers();


Har class ke paas ek modifier hota hai (jaise public, abstract, final).

getModifiers() ek integer flag return karta hai jo modifiers ko represent karta hai.

Check karna modifiers:

if (Modifier.isPublic(m))
    System.out.println("Public");
if (Modifier.isFinal(m))
    System.out.println("Final");
if (Modifier.isAbstract(m))
    System.out.println("Abstract");


Agar class public hai → "Public" print karega.

Agar class final hai → "Final" print karega.

Agar class abstract hai → "Abstract" print karega.

Output (Graphics class ke liye):

java.awt.Graphics ek public abstract class hai.

Isliye output hoga:

Public
Abstract


✅ Summary in short:

Ye program check karta hai ki di gayi class (yaha java.awt.Graphics) public, final, ya abstract hai.

Reflection ka use karke modifiers nikalta hai aur print karta hai.  */