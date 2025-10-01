package basicJava;

public class MyClasss {
    public void display() {
    	System.out.println("This is display");
    	Boy b=new Boy("Mehedi",27);
		Girl g=new Girl("Salma",23);
		
		b.move();
		b.eat();
		b.play();
		
		g.move();
        g.eat();
        g.cook();
    }
	public static void main(String[] args) {
		MyClasss m=new MyClasss();
		m.display();
	}

}
