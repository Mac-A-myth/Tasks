package outer;

public class Tiger extends Animal {
void eat()
{
	super.eat();
	System.out.println("Eats only Non Veg");
}
void run()
{
	System.out.println("Runs fast");
}
public static void main(String[] args) {
	Tiger t=new Tiger();
	t.run();
	t.eat();
}
}
