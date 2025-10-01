package basicJava;

public class Book {
   String title,author,sbn;
   Book(String title,String author,String sbn){
	   this.title=title;
	   this.author=author;
	   this.sbn=sbn;
   }
   void display() {
	   System.out.println("Title="+title);
	   System.out.println("Author="+author);
	   System.out.println("SBN="+sbn);
	   
   }
	
}
