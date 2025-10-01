package basicJava;

public class Student extends Person{
	private int id;
	private double cgpa;
	
	public Student(String name,int age,int id,double cgpa) {
		super(name,age);
		this.id=id;
		this.cgpa=cgpa;
	}
	@Override
	public void display() {
		super.display();
   	    System.out.println("ID : "+id);
   	    System.out.println("CGPA : "+cgpa);
	  
	}

	public static void main(String[] args) {
		Student s=new Student("Puspita",25,27,3.97);
		s.display();
		

	}

}
