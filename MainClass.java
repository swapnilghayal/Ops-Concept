import a.b.c.d.e.Demo;
import java.io.*;
class MainClass
{

	public static void main(String args[])
	{

	try{
	Class c=Class.forName("a.b.c.d.e.Demo");
	Demo d1=(Demo)c.newInstance();
	d1.a=10;
	d1.b=20;
	d1.display();
	System.out.println("program started");
	}catch(ClassNotFoundException | InstantiationException | IllegalAccessException e){
	System.out.println(e);
	}
	
	InputStreamReader isr=new InputStreamReader(System.in);
	
	BufferedReader br=new BufferedReader(isr);
	System.out.println("Enter value");
	String s1=null;
	try{
	s1=br.readLine();
	
	
	
	}catch(IOException e){
	System.out.println(e);
	}
	System.out.println(s1);
		
	System.out.println("program ended");
	}
}