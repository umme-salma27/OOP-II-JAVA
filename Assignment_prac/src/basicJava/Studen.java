package basicJava;

public class Studen extends Person{
  private int id;
  private double cgpa;
  public Studen(String name,int age,int id,double cgpa) {
	  super(name,age);
	  this.id=id;
	  this.cgpa=cgpa;
  }
  public void display()
  {
	  super.display();
	  System.out.println("ID="+id);
	  System.out.println("Cgpa="+cgpa);
  }
	public static void main(String[] args) {
		Studen s=new Studen("Salma",24,27,4.00);
        s.display();
	}

}
