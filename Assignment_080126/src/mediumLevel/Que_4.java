package mediumLevel;
import java.util.Scanner;

public class Que_4 {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		int units = input.nextInt();
		
		if(units <= 100) {
			System.out.println("LOW USAGE");
		}else if(units >=101 && units <=300) {
			System.out.println("MIDIUM USAGE");
		}else {
			System.out.println("HIGH USAGE");
		}
		input.close();
		
	}

}