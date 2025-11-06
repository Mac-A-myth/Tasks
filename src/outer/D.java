package outer;

class C extends B{
	C()
	{ super(5);
		System.out.println("AB");
	}
	C(int x)
	{
		System.out.println("The Value is"+ x);
	}
}
public class D extends C{
	D()
	{   super(10);
		System.out.println("CD");
	}
	D(int x)
	{
		System.out.println("The Value is"+ x);
	}
	public static void main(String[] args) {
		new D();
	}
}