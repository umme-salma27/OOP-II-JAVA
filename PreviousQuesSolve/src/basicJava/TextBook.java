package basicJava;

public class TextBook extends Book{
	
	String Subject;
	TextBook(String Subject){
		super("Introduction to OOP","Games Gosling","24578");
		this.Subject=Subject;
	}
	void display() {
		 super.display();
		 System.out.println("Subject = "+Subject);
	}
	public static void main(String[] args) {
		TextBook t=new TextBook("OOP");
		t.display();

	}

}
