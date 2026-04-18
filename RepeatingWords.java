package ClassProgram;

import java.util.HashMap;
import java.util.Map;

public class RepeatingWords {

	public static void main(String[] args) 
	{
		String S1= 
				"I am from chennai and i have travelled pune,chennai,mumbai,kolkata,kochi "
				+ "and hyderabad and i love kolkata because kolkata food is awesome";
		
		
		S1 = S1.toLowerCase().replace(",", "");
		
		String[] words = S1.split("");
		
		//System.out.println(S1);
		
		Map<String,Integer> m1 = new HashMap<>();
		
		for(String Word : words)
		{
			m1.put(Word,m1.getOrDefault(Word,0)+1);
			//System.out.println(m1);
		}
		
		 for (String key : m1.keySet()) 
		 {
	            if (m1.get(key) > 1) 
	            {
	                System.out.println(key + " : " + m1.get(key));
	            }

	}

	}
	
}
