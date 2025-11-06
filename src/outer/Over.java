package outer;

public class Over {
void eat()
{
	System.out.println("Hehe");
}
int eat(int a)
{
int n =5*a;
System.out.println(n);
return n;
}
public static void main(String[] args) {
	int d=5;
	Over o =new Over();
	o.eat();
	o.eat(d);	
}
}
