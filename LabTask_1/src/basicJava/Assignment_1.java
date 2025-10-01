package basicJava;

public class Assignment_1 {

	public static void main(String[] args) {
       int i,a=20,b=50;
		
		for(i=1 ; i<=5 ; i++)
		{
			System.out.println("Hello Class..");
		}
		int sum=a+b;
		System.out.println("Sum = " +sum);
		
		Information obj1 = new Information();
		obj1.display();
		
        Calculator obj2 = new Calculator();
        obj2.display();
        
        AssignName obj3 = new AssignName();
        obj3.display();
        
        Area obj4= new Area();
        obj4.display();
        
        Equation_Solve obj5 = new Equation_Solve();
        obj5.display();
	}

}
