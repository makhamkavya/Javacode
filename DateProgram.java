package ClassProgram;

import java.util.Date;

public class DateProgram {

	public static void main(String[] args) {
		 
		Date D1 = new Date(); //try to call a constructor
		System.out.println(D1.getTime());//epoch time converter
		
		Date D2 = new Date(D1.getTime());
		System.out.println(D2);
		
	/*	Date D3 = new Date(D1.getTime()+(1000*60*60*24*18));
		System.out.println(D3);
		
		Date D4 = new Date(D1.getTime()-(1000*60*60*24*18));
		System.out.println(D4);  */

		

	}

	
}
