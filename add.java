class add
{

	public static void main(String args[])
	{

		int a=5;
		int b=0;
		System.out.println("program started");
		try{
		int c=a/b;
		System.out.println(c);
		}catch(ArithmeticException e){
		System.out.println(e);
		}
		System.out.println("program ended");
	}

}