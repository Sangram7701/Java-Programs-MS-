class Employee
{
    // Instance Variables
    int empId;
    String empName;
    double salary;

    // Static Variable
    static String companyName = "TCS";

    // Constructor
    Employee(int id, String name, double sal)
    {
        empId = id;
        empName = name;
        salary = sal;
    }

    // Instance Method - to display employee details
    void displayEmployee()
    {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
        System.out.println("Company: " + companyName);
        System.out.println("-------------------------------");
    }

    // Instance Method - to give salary hike
    void giveHike(double percentage)
    {
        salary = salary + (salary * percentage / 100);
        System.out.println(empName + " got a hike of " + percentage + "%");
    }

    // Static Method - to change company name
    static void changeCompanyName(String newCompany)
    {
        companyName = newCompany;
    }

    // Main Method
    public static void main(String[] args)
    {
        // Creating objects
        Employee e1 = new Employee(101, "Ankit", 50000);
        Employee e2 = new Employee(102, "Priya", 60000);

        // Display initial details
        e1.displayEmployee();
        e2.displayEmployee();

        // Giving hike
        e1.giveHike(10);  // 10% hike
        e2.giveHike(5);   // 5% hike

        // Display after hike
        e1.displayEmployee();
        e2.displayEmployee();

        // Changing company name
        Employee.changeCompanyName("Infosys");

        System.out.println("--- After changing company name ---");

        // Displaying again to see new company name
        e1.displayEmployee();
        e2.displayEmployee();
    }
}
