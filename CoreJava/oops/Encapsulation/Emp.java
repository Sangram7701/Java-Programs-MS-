class Emp {
    static String cname = "TCS"; // Static variable (shared by all objects)
    String name;                 // Instance variable
    int salary;                  // Instance variable

    void get(String s1, int s2) {
        name = s1;   // Assign instance variable
        salary = s2; // Assign instance variable
    }

    void show() {
        System.out.println(name);
        System.out.println(salary);
        System.out.println(cname); // Static variable can also be accessed in instance method
    }

    static int add(int a, int b) { // Static method
        return a + b;
    }

    public static void main(String s[]) {
        Emp e1 = new Emp();

        e1.get("lalu", 101); // Assign values to e1
        e1.show();           // Display values

        // Access static variable in different ways
        System.out.println(cname);       // Direct access (same class)
        System.out.println(Emp.cname);   // Class name access

        // Call static method in different ways
        int z = Emp.add(10, 20);
        System.out.println(z);

        z = add(10, 200); // Direct call (same class)
        System.out.println(z);
    }
}

class Demo {
    public static void main(String s[]) {
        Emp e2 = new Emp();

        e2.get("rabari", 51); // Assign values to e2
        e2.show();

        int z = Emp.add(10, 30); // Call static method from another class
        System.out.println(z);

        System.out.println(Emp.cname); // Access static variable from another class
    }
}






/*
Flow of Execution
1. When Emp.main() runs
Emp e1 = new Emp();

Object e1 ban gaya, static cname already "TCS" hai (shared by all objects).

e1.get("lalu", 101);

name → "lalu"

salary → 101

e1.show();
Output:

nginx
Copy
Edit
lalu
101
TCS
System.out.println(cname); → "TCS" print

System.out.println(Emp.cname); → "TCS" print

Emp.add(10, 20); → returns 30 → print 30

add(10, 200); → returns 210 → print 210

Output till now from Emp.main():

nginx
Copy
Edit
lalu
101
TCS
TCS
TCS
30
210
2. When Demo.main() runs
Emp e2 = new Emp();

New object e2 ban gaya, static cname still "TCS".

e2.get("rabari", 51);

name → "rabari"

salary → 51

e2.show();
Output:

nginx
Copy
Edit
rabari
51
TCS
Emp.add(10, 30); → returns 40 → print 40

System.out.println(Emp.cname); → "TCS"

Output from Demo.main():

nginx
Copy
Edit
rabari
51
TCS
40
TCS
Final Combined Output (Both mains separately)
If you run Emp.main():

nginx
Copy
Edit
lalu
101
TCS
TCS
TCS
30
210
If you run Demo.main():

nginx
Copy
Edit
rabari
51
TCS
40
TCS
Important Points Learned
Static variable (cname) → common for all objects.

Instance variable (name, salary) → separate for each object.

Static method (add) → belongs to class, no object required.

Static variable/method can be accessed:

Directly (inside same class main)

With class name (Emp.cname, Emp.add())

Through object (not recommended for static)     */