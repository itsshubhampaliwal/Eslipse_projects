package revsion;

public class TryAndCatch {

	public static void main(String[] args) {
		int income []= new int [2];
		
		income[0]=100000;
		
		try
		{
			income[1]=200000;
			income[2]=300000;
		}
		catch(ArrayIndexOutOfBoundsException s1)
		{
			System.out.println("ArrayIndex Exception Handeld");
		}
		catch(NullPointerException N1)
		{
			System.out.println("Null Exception Handled");
		}
		
		System.out.println("Out of Try & Catch");

	}

}
