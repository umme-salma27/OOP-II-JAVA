package basicJava;

public class Girl extends Human{
	public Girl(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	public void cook()
	{
		System.out.println(name+ " is cooking rice");
	}
}
