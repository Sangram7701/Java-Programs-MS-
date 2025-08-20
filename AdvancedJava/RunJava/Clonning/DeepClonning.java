//Deep Cloning (Nested Object bhi Clone hota hai)

class Address implements Cloneable {
    String city;
    Address(String city) {
        this.city = city;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

class Person implements Cloneable {
    String name;
    Address address;

    Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public Object clone() throws CloneNotSupportedException {
        Person cloned = (Person) super.clone();
        cloned.address = (Address) address.clone(); // deep clone
        return cloned;
    }
}

public class DeepClonning {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address addr = new Address("Delhi");
        Person p1 = new Person("Raj", addr);
        Person p2 = (Person) p1.clone();

        p2.address.city = "Mumbai"; // change p2 address

        System.out.println(p1.address.city); // Delhi 
        System.out.println(p2.address.city); // Mumbai
    }
}

/*Program Flow :

p1 bana with nested Address("Delhi").

p2 deep clone kiya, matlab Address ka bhi naya object bana.

Jab p2.address.city change kiya → p1 unaffected.

Dono ka nested object alag-alag hai → this is deep cloning. */