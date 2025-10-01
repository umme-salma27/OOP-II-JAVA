package basicJava;

public class Employee {
	int idd;
    String namee;

    Employee(int id, String name) 
    {
        idd = id;
        namee= name;
    }

    void displayInfo() 
    {
        System.out.println("ID: " + idd);
        System.out.println("Name: " + namee);
    }
    public static void main(String[] args)
    {
    	Employee obj1 = new Employee(1, "John");
        Employee obj2 = new Employee(2, "Jane");

        obj1.displayInfo();
        obj2.displayInfo();
    } 

}
