package a.b.c.d.e;
import java.util.*;

public class Demo
{

	public int a,b;
	public void display()
	{
	System.out.println("a="+a+"b="+b);
	}

	public Demo Clone()
	{
	Demo d1=null;
	try{
	 d1=(Demo)super.clone();
	}catch(CloneNotSupportedException e){
	System.out.println(e);
	}
	return d1;
	}
}