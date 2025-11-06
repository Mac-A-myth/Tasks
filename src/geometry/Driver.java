package geometry;

public class Driver extends Car {

	@Override
	public void start() {
		System.out.println("Start the car");
	}

	@Override
	public void increaseSpeed() {
		System.out.println("Increase speed");
	}

	@Override
	public void stop() {
		System.out.println("Stop the car");
	}
	
	public static void main(String[] args) {
		Driver d =new Driver();
		d.color();
		Driver.brandName();
		d.start();
		d.increaseSpeed();
		d.stop();
	}
}
