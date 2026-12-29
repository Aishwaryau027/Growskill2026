package dailyAssignment;

public class Program3_CalculatorUsingSwitchCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=20;
		int num2=6;
		char operator='%';
		switch(operator)
		{
		case'+':
			System.out.println("Result: "+ (num1+num2));
			break;
		case'-':
			System.out.println("Result:" +(num1-num2));
			break;
		case'*':
			System.out.println("Result:" +(num1*num2));
			break;
		case'/':
			if (num2 != 0) {
                System.out.println("Result: " + ((double) num1 / num2));
            } else {
                System.out.println("Cannot divide by zero");
            }
            break;
		case '%':
		    if (num2 != 0) {
		        System.out.println("Result: " + (num1 % num2));
		    } else {
		        System.out.println("Cannot divide by zero");
		    }
		    break;
            default:
            	System.out.println("Invalid Operator");
		}

	}

}
