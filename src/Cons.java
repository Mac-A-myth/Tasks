
public class Cons {
Cons(){
	this(4); 
	System.out.println("Constructor  hehe");
}
Cons(int x)
{
	this("Tom");
	System.out.println("Cat has "+x+"legs" );
}
Cons(String name)
{
	this.eat();
	System.out.println("Cat name is"+ name);
}
void eat()
{
	System.out.println("Eats Rats");
}
public static void main(String[] args) {
	new Cons();
}
}
