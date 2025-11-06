package geometry;
public class Triangle {
public void drawShape()
{
	 int i, j,n=5
			 ;
     for (i = 0; i < n; i++) {
         for (j = 0; j < n; j++) {
             if (i == 0 || j == 0 || i == n - 1
                 || j == n - 1) {
                 System.out.print("* ");
             }
             else {
                 System.out.print("   ");
             }
         }
         System.out.println();
}
}    

public static void main(String[] args) {
  Triangle t = new Triangle();
  t.drawShape();
}
}