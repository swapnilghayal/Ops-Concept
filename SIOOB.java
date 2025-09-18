class SIOOB
{
	public static void main(String args[])
	{
		
	System.out.println("program started ");
	
	String s1="india";
	try{
	System.out.println(s1.charAt(8));
	}catch(StringIndexOutOfBoundsException e){
	System.out.println(e);
	}
	System.out.println("program ended");
	}

}