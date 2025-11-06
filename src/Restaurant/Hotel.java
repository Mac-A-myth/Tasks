package Restaurant;

public class Hotel implements VegFood,NonVegFood{

	public int totalPrice=0;
	@Override
	public void chillyChicken() {
		System.out.println("Chilly Chicken : 150");
		totalPrice+=150;
	}

	@Override
	public void shawarma() {
		System.out.println("Shawarma : 120");
		totalPrice+=120;
	}

	@Override
	public void alfahm() {
	System.out.println("Alfahm : 200");
	totalPrice+=200;
	}


	@Override
	public void paneerButter() {
		System.out.println("Paneer Butter: 180");
		totalPrice+=180;
	}

	

}
