package CodingStandards;
/**
 * This class demonstrates addition of two numbers.
 * @author surosh
 */
public class AdditionProgram {
	//Main method-execution starts here
	public static void main(String[]args) {
		int firstNumber=10;
		int secondNumber=20;
		int sum=addNumbers(firstNumber,secondNumber);
		System.out.println("sum:"+sum);
	}
	/**
	 * Adds two integer numbers.
	 * @param firstNumber first integer
	 * @param secondNumber second integer
	 * @return sum of two numbers
	 */
	public static int addNumbers(int firstNumber,int secondNumber) {
		return firstNumber + secondNumber;
}
}

	
 
