package basicJava;

public class Vehicle {
   protected int speed;
   public Vehicle(int speed) {
	   this.speed=speed;
   }
   public void display() {
	   System.out.println("Vehicle speed is = "+speed);
   }
}
