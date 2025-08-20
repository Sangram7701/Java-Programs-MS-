import java.lang.reflect.Method;

class GetMethods
{
	private double div(int numberA,int numberB)
	{
		return numberA / numberB;
	}
}

class Main
{
	public static void main(String[] args)throws Exception
	{
		GetMethods m1=new GetMethods();
		Class clazz = m1.getClass();
		//m1.div(10,10);
		//Method method = clazz.getMethod("div", new Class[] { int.class, int.class });
		Method method = clazz.getDeclaredMethod("div",int.class,int.class);
		method.setAccessible(true);
		System.out.println("Method name : "+method.getName());
		Double z=(Double)method.invoke(m1,10,5);
		System.out.println(z.doubleValue());
	}
}

/*is program mein humne Reflection ka use kiya hai ek private method div() ko runtime par access karne ke liye. 
Normally Java mein private methods accessible nahi hote, lekin setAccessible(true) se hum access aur invoke dono kar sakte hain.
Ye technique debugging tools, frameworks ya unit testing tools mein useful hoti hai jahan hume runtime pe internals inspect
karne hote hain. */
