package dailyAssignment;

public class Program2_PrintFactor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12;
		System.out.println("factors of 12 are:");
		for(int i=1; i<=num;i++)
		{
			if(num % i == 0) 
			{
                System.out.println(i);
			}
			
		}

	}

}
