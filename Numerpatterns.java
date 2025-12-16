
public class Numerpatterns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for (int a = 1; a <= 5; a++) {
			for (int b = 1; b<=a; b++) {
				System.out.print(b);
				
			}
			
			System.out.println();
		}	
			for (int a = 4; a>= 1;a--) {
				for (int b = 4; b >=5-a; b--) {
					System.out.print(b);
			}
				System.out.println();
		}
	}

}