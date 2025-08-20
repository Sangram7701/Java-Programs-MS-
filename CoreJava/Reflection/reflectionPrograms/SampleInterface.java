import java.lang.reflect.*;
import java.awt.*;
import java.io.*;

class SampleInterface
{
    public static void printInterfaces(Object o)
    {
        Class c = o.getClass();
        Class inter[] = c.getInterfaces();

        for (int i = 0; i < inter.length; i++)
        {
            System.out.println(inter[i].getName());

            if (inter[i].getName().equals("java.io.Serializable"))
            {
                System.out.println("My class parent interface is Serializable");
            }
        }
    }

    public static void main(String s[])
    {
        // Example object (Toolkit class implements Serializable)
        Toolkit t1 = Toolkit.getDefaultToolkit();
        printInterfaces(t1);
    }
}
