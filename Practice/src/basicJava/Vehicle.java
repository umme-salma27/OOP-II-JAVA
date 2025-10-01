package basicJava;

public class Vehicle {
 protected int speed;
 
 public Vehicle(int speed) {
	 this.speed=speed;
 }
 public void move()
 {
	 System.out.println("Vehicle speed is "+speed);
 }
 public void carry()
 {
	 System.out.println("Vehicle carry"); 
 }
}
