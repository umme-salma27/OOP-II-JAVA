package basicJava;

public class Boy extends Human{
	public Boy(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	public void play()
	{
		System.out.println(name+ " is playing football");
	}

}
