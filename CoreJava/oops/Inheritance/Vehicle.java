abstract class Vehicle
{
	abstract void start();
}
class Car extends Vehicle
{
	void start()
	{
		System.out.println("Car Starts with key");
	}
}
class Scooter extends Vehicle
{
	void start()
	{
		System.out.println("Scooter Starts with key");	
	}
	public static void main(String[] args)
	{
		//Vehicle v = new Vehicle();
		Car c = new Car();
		c.start();
		
		Scooter s = new Scooter();
		s.start();
	}
}