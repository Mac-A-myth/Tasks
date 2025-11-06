package geometry;

public class Circle implements shape{

	@Override
	public void drawShape() {
		int radius =3;
		int size = 2 * radius + 1;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int x = i - radius;
                int y = j - radius;
                if (x * x + y * y <= radius * radius + 1) { 
                    System.out.print(" *"); 
                } else {
                    System.out.print("   "); 
                }
            }
            System.out.println(); 
        }
	}
	public static void main(String[] args) {
		Circle c = new Circle();
		c.drawShape();
	}

}
