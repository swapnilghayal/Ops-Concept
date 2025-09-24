class MainClassthrow
{
	public static void main(String args[])
	{
	System.out.println(" program started ");
	throwKey d1=new throwKey();
	try{
	d1.login(9);
	}catch(ArithmeticException  e)
	{
	System.out.println(e);
	}
	
	System.out.println("program ended");
	}
}