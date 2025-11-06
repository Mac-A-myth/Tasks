package Restaurant;

public class Customer extends Hotel {
public void displayBill()
{ 
	System.out.println("Total Bill: "+totalPrice);
	System.out.println("-----------------------------------");
}
public static void main(String[] args) {
	Customer c = new Customer();
	NonVegFood nvf=new Customer();
	Hotel h =new Customer();
	c.alfahm();
	c.chillyChicken();
	c.paneerButter();
	c.displayBill();
	nvf.alfahm();
	h.paneerButter();
}
}
