package ClassProgram;

import java.util.Date;

public class FutureDateProgram 
{

		public static void main(String[] args) 
		{
			 
			Date D1 = new Date(); //try to call a constructor
			System.out.println(D1.getTime());//epoch time converter
			
			Date D2 = new Date(D1.getTime()+(1000*60*60*24*18));
			System.out.println(D2);
			

		}

		
	}
