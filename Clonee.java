public class Clonee
{

	public int a,b;
	public void display()
	{
	System.out.println("a="+a+"b="+b);

	}
	public Demo Clone()
	
	{
	Clonee c1=null;
	try{
	c1=(Clonee)super.Clonee();
	}	
	catch(CloneNotSupportedException e){
	System.out.println(e);

	}
	
	}
	
	
}