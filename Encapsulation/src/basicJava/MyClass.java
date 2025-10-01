package basicJava;

public class MyClass {

	public static void main(String[] args) {
		Persons p = new Persons();
        p.setName("Salma");
        p.setId(8);
        p.setCgpa(4.0);
        System.out.println("NAME = " +p.getName());
        System.out.println("ID = " +p.getId());
        System.out.println("CGPA = " +p.getCgpa());
	}

}
