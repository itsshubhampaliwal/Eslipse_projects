package MS_Didi;

import java.util.Scanner;

public class Take_Input {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		String Name = sc.nextLine();
		String name = sc.next(); //places the cursor in the same line after reading the input

		int Int = sc.nextInt();
		double Double = sc.nextDouble();
		
		double multiply = Int*Double;
		
		System.out.println(name);
		System.out.println(Name);
		System.out.println(Int);
		System.out.println(Double);
		System.out.println(multiply);
		//System.out.println(sc);
		
		
		
		
		
		

	}

}
