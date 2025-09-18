class NASE
{
	public static void main(String args[])
	{
	System.out.println("program started");
	
	try{
	int a[]=new int[-1];
	}catch(NegativeArraySizeException e){
	System.out.println(e);
	}
	System.out.println("program ended");
	}

}