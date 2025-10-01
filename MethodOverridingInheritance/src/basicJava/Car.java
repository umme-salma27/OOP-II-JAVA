package basicJava;

public class Car extends Vehicle{
    private int speed;
    public Car() {
    	super(100);
    	this.speed=20;
    }
    public void display() {
    	super.display();
    	System.out.println("Car speed is = "+speed);
    }
	public static void main(String[] args) {
		Car c=new Car();
		c.display();

	}

}
