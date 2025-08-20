//Shallow Cloning (Using clone() Method)

class Address {
    String city;
    Address(String city) {
        this.city = city;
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
        return super.clone(); // shallow copy
    }
}

public class ShallowClonning {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address addr = new Address("Delhi");
        Person p1 = new Person("Raj", addr);
        Person p2 = (Person) p1.clone();

        p2.address.city = "Mumbai"; // change nested object

        System.out.println(p1.address.city); // Mumbai 
        System.out.println(p2.address.city); // Mumbai
    }
}


/*Program Flow :

p1 bana with name = Raj and address = Delhi.

clone() se p2 banaya — shallow copy.

p2.address.city change kiya → wo change p1 me bhi reflect hua.

Kyunki address reference ka same object share ho raha hai (shallow cloning ka drawback).*/