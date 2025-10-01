package basicJava;

public class Book {
   String Title;
   String Author;
   String SBN;
   
   Book(String Title, String Author,String SBN){
	   this.Title=Title;
	   this.Author=Author;
	   this.SBN=SBN;
   }
   void display() {
	   System.out.println("Title = "+Title);
	   System.out.println("Author = "+Author);
	   System.out.println("SBN = "+SBN);
   }
   
}
