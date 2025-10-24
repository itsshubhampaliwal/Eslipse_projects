package manish;

class bank
{
	
	String name = "Archana";
	
	static void add()
	{
		System.out.println("Bank class");
		
		
	}
}

class Atm extends bank
{
	static void add()
	{
		System.out.println("add method");
	}
}

public class Cash extends Atm
{

	public static void main(String[] args) {
		
		Cash c1 =new Cash();
        String n = c1.name;
		System.out.println(c1.name);
		System.out.println(n);
		add();
	
	

	}

}
