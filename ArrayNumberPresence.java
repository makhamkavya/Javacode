package ClassProgram;

public class ArrayNumberPresence {

	public static void main(String[] args) {
		
		int [] array = new int[5];
		
		array [0] = 45;
		array [1] = 54;
		array [2] = 96;
		array [3] = 12;
		array [4] = 89;
		
		int numberToCheck = 12;
				
	  for(int i =0; i <array.length; i++)
	  {
	  if(numberToCheck==array[i])//if(numberToCheck==45)
      {
              System.out.println("Yes the given number is a part of the array");
              System.out.println("At the index position-> "+i);
      }
	  }
	}
}