package Restaurant;

public interface VegFood {
	public static void gobiManchurian()
	{
		System.out.println(" ");
	}
	public  void paneerButter();
	public static void kadaiVeg()
	{
		System.out.println(" ");
	}
	public static void fly()
	{
		System.out.println("Flies Fast");
	}
	public static void main(String[] args) {
		VegFood v =()->{System.out.println("Yum");};
	}
}
