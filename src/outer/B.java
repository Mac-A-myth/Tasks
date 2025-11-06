package outer;
class A
{
	A(int x)
	{
		System.out.println("The value of x is "+x);
	}
	A()
	{
		System.out.println("default");
	}
}
public class B extends A {
	B()
	{
		System.out.println("Hihi");
	}
	B(int x)
	{
		super(x);
		System.out.println("B class x value is "+x);
	}
public static void main(String[] args) {
	A b=new B();

}
}
