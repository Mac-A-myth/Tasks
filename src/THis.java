
public class THis {
int amount=2000;
void balance()
{
	System.out.println("Balance is "+ amount);
}
void withdraw(int amount)
{
	if(amount>this.amount)
	{
		System.out.println("Insufficient Balance");
	}
	else {
		this.amount-=amount;
	}
}
void deposit(int amount) {
	this.amount+=amount;
}
public static void main(String[] args) {
	THis t=new THis();
	t.balance();
	t.withdraw(5000);
	t.deposit(2000);
	t.balance();
	t.withdraw(500);
	t.balance();
}
}
