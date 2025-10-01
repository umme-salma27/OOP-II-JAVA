package basicJava;

public class News {
    
    void display(String headline) {
        System.out.println("Headline: " + headline);
    }

    
    void display(String headline, String details) {
        System.out.println("Headline: " + headline);
        System.out.println("Details: " + details);
    }

    
    void display(String headline, String details, int viewCount) {
        System.out.println("Headline: " + headline);
        System.out.println("Details: " + details);
        System.out.println("Views: " + viewCount);
    }

  
    public static void main(String[] args) {
        News news = new News();
 
        news.display("Breaking News: Major Earthquake Strikes City!");
       
        news.display("Weather Alert", "Heavy rains expected tomorrow in multiple regions.");

        news.display("Sports Update", "Local team wins championship after a thrilling final.", 15000);
    }
}
