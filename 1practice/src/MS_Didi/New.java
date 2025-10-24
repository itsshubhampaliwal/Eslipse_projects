package MS_Didi;

public class New{
	
	public static void main(String[] args) {
		
		// Printing output in three ways
		System.out.println("Hello World");
		System.out.print("I am Shubham Paliwal\n");
		System.out.println("Vaibhav\n");
		
		//Printing Star pattern
		System.out.println("*\n**\n***\n****");
		
		//Variables
		
		int salary = 125000;
		double tax = 10000.55999;
		double inhand = salary-tax;
		
		System.out.println(salary-tax);
		System.out.println(inhand);
		
		String name = new String("Shubham_Paliwal");
		int[] Emp_ID = new int[2];
		
		Emp_ID[0] = 1001;
		//Emp_ID[2] = 1002;

		System.out.println(Emp_ID);
	}
}