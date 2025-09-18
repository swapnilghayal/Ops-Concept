class NumberFormatE
{

	public static void main(String args[])
	{
	System.out.println("progam started");
	String s1="123";
	int a=0;
	try{
	a=Integer.parseInt(s1);
	}catch(NumberFormatException e){
	System.out.println(e);
	}
	System.out.println(a);
	System.out.println("program ended");
	}


}