package basicJava;

public class TextBook extends Book{
	String subject;
	TextBook(String subject){
		super("Introduction to OOP","James Gosling","09877");
		this.subject=subject;
	}
	void display() {
		super.display();
		   System.out.println("Subject="+subject);
	}

	public static void main(String[] args) {
		TextBook t=new TextBook("OOP");
		t.display();

	}

}
