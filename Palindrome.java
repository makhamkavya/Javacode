package ClassProgram;

public class Palindrome {

	public static void main(String[] args) 
	{
		
		String input = "madam";
		String output = "";
		
		for(int i= input.length()-1;i>=0;i--)
		{
			char c1 = input.charAt(i);
					output = output + c1;
		}
					
					boolean b1 = input.equals(output);
					if(b1==true)
					{
						System.out.println("it is palindrome");
					
					}
					else
					{
						System.out.println("it is not palindrome");
					}
			
			
		}

	}


