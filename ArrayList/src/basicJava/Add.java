package basicJava;
import java.util.ArrayList;

public class Add {
    public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<Integer>(5);
		
		arr.add(5);
		arr.add(10);
		arr.add(15);
		
		 for (int i : arr) {
	     System.out.println(i);
	     }
		
         System.out.println("Using get method = "+arr.get(0));
		 System.out.println("---------------------");
		
	    arr.set(1, 30);
		 System.out.println("Updated ArrayList using set method = " + arr);
		 System.out.println("---------------------");
		arr.remove(0);
		 System.out.println("Updated ArrayList using remove method = " + arr);
		 System.out.println("---------------------");
		 System.out.println("Size of the arraylist = " + arr.size());
		 System.out.println("---------------------");
		arr.clear();
	     System.out.println("Cleared the arraylist : " + arr);
	     System.out.println("---------------------");
		}

}
