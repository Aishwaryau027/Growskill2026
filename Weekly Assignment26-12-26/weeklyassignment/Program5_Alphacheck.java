package weeklyassignment;

public class Program5_Alphacheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch='G';
		
		if(ch>=65 && ch<=90)
		{
			System.out.println(ch+" is an Upper Letter");
		}
	
		else if(ch>=97 && ch<=122)
		{
			System.out.println(ch+" is an Lower Letter");
		}
		else 
		{
			System.out.println(ch+" It's not an English Letter");
		}

	}

}
