package basicJava;

public class Employee {
 String name;
 int id;
 Employee(int id,String name){
	 this.id=id;
	 this.name=name;
	 this.displayinfo();
 }
 void displayinfo() {
	 System.out.println("ID = "+id);
	 System.out.println("Name = "+name);
	 
 }
	public static void main(String[] args) {
		Employee obj1=new Employee(27,"asdfsdfgh");
		Employee obj2=new Employee(344,"lkjhg");
		

	}

}
