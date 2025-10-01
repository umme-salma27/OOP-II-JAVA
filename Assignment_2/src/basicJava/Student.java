package basicJava;

public class Student {
    String name, city;
    int age;

    void printData() 
    {
        System.out.println("Name: " + name + ", City: " + city + ", Age: " + age);
    }
    public static void main(String[] args)
    {
    	Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Alice";
        s1.city = "New York";
        s1.age = 20;

        s2.name = "Bob";
        s2.city = "Los Angeles";
        s2.age = 22;

        s1.printData();
        s2.printData();
    }
}


