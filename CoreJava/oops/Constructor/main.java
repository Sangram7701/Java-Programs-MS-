class Constructor
{
	int salary;
		Constructor(int salary)
		{
			System.out.println("Constructor object created...");
			this.salary = salary;
			System.out.println(salary);
		}
}		
	
	public class main
	{
		public static void main(String[] args)
		{
		Constructor c = new Constructor(10);
		}
	}