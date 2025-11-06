package Movie;

public class Theatre3 implements MalayalamMovies,TamilMovies {

	@Override
	public void getTDetails() {
		System.out.println("Dies Irae: 200");
		System.out.println("Pet Detective: 100");
	}

	@Override
	public void getDetails() {
		System.out.println("Bison: 200");
		System.out.println("Bahubali : 150");
	}
	

}
