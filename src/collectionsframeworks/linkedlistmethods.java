package collectionsframeworks;

import java.util.LinkedList;

public class linkedlistmethods{
	public static void main(String[] args) {
LinkedList<String> cities = new LinkedList<>();
 
       
       cities.add("ap");
       cities.addFirst("Muna");
       cities.addFirst("Delhi");
       cities.addFirst("Chennai");
       cities.addFirst("bai");
       cities.add("Muni");
 
       System.out.println(cities);  // [Delhi, Mumbai,,ap,muna,Chennai,bai,muni]
   }
}
 