package mediumLevel;
import java.util.Scanner;

public class Que_5 {
	public static void main(String[] args) {
		
		Scanner rj = new Scanner(System.in);
		
		int salary = rj.nextInt();
		int experience = rj.nextInt();
		
		if(salary >= 30000 && experience>=3) {
			System.out.println("BONUS ELIGIBLE");
		}else {
			System.out.println("NOT ELIGIBLE");
		}
		rj.close();
		
	}
}