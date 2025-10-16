package collectonstask;
import java.util.ArrayList;
public class task1 {

	    public static void main(String[] args) {
	 ArrayList<String> movies = new ArrayList<>();

	        movies.add("jalsa");
	        movies.add("athadu");
	        movies.add("kushi");
	        movies.add("bheemla nayak");
	        movies.add("tholiprema");
            System.out.println(movies);
                                              //jalsa  jailer tammudu bhemmla nayak tholiprema
	        movies.add(4, "jailer"); 
            System.out.println(movies);
	    
	        movies.set(1, "tammudu");
            System.out.println(movies);
	    
	        movies.remove("tholiprema");   //jalsa tammudu kushi bheemla nayak jailer
            System.out.println(movies);
	   
	        System.out.println("Movies using traditional for loop:");
	        for (int i = 0; i < movies.size(); i++) {
	            System.out.println(movies.get(i));
	        }

	        System.out.println("Movies using enhanced for loop:");
	        for (String movie : movies) {
	            System.out.println(movie);  
	        }
	    }

		
	}

