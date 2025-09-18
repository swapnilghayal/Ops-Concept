class AIOOB
{

	public static void main(String args[])
	{
	System.out.println("program started");
	int a[]={10,20};
	try{
	System.out.println(a[2]);	
	}catch(ArrayIndexOutOfBoundsException e)
	{
	System.out.println(e);
	}
	System.out.println("program ended");
	}
}