class throwsKeyword
{
	

	private void home()
	{
	System.out.println("welcome to 2nd home ");
	}
	
	public void login(int age) throws ClassNotFoundException,InstantiationException
	{
	
	System.out.println("welcome to our website ");
	if(age>70)
		home();
	else
		throw new ArithmeticException();
	System.out.println("thank u for visit");

	}


}