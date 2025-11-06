package Movie;
package Movie;

public interface MalayalamMovies {
public void getDetails();
}

package Movie;

public interface TamilMovies {
	public void getTDetails();
}


package Movie;

public class Theatre1 implements MalayalamMovies
{
    @Override
	public void getDetails()
    {
		System.out.println("Dies Irae: 200");
		System.out.println("Pet Detective: 100");
	
    }
}
package Movie;

public class Theatre2 implements TamilMovies
	{
	    @Override
		public void getTDetails()
	    {
			System.out.println("Bison: 200");
			System.out.println("Bahubali : 150");
	    }
	    public static void main(String[] args) {
			TamilMovies m=new Theatre2();
			m.getTDetails();
		}
	}


public class Customer extends Theatre3 {
	public void menu()
	{
		System.out.println("Hello there");
	}
	public static void main(String[] args)
	{
		Theatre3 t= new Customer();
		t.getDetails();
		t.getTDetails();
	}
}