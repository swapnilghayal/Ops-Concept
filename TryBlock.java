class TryBlock
{
	public static void main(String args[])
	{
	System.out.println("program started");
	String s1[]=null;
	int a=0;
	try{
	a=Integer.parseInt(s1[9].substring(8));
	}catch(NumberFormatException e)
	{
	System.out.println("catch 1");
	}catch(ArrayIndexOutOfBoundsException e){
	System.out.println("catch 2");
	}catch(NullPointerException e){
	System.out.println("catch 3");
	
	}catch(Exception e){
	System.out.println("catch 4");
	}
	
	System.out.println("program ended");
	}

}