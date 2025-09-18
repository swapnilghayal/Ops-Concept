class MainClasse1
{
	public static void main(String args[])
	{
	System.out.println("program started");
	Demoo1 d1=null;
	try{
	 d1=(Demoo1)new Demoo();
	}catch(ClassCastException e){
	System.out.println(e);
	}
	System.out.println(d1);
	System.out.println("program ended");
	}

}