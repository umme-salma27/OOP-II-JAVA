package basicJava;

public class Employee {
	private String name;
	private int id;
	private double salary;
	
	public Employee(String name,int id,double salary) {
		this.name=name;
		this.id=id;
		this.salary=salary;
	}
	public void setName() {
		this.name=name;
	}
	public void setId() {
		this.id=id;
	}
	public void setSalary() {
		this.salary=salary;
	}
	
	public String getName() {
		return name;
	}
	public int getId() {
		return id;
	}
	public double getSalary() {
		return salary;
	}

}
