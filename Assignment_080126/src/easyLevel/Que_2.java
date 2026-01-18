package easyLevel;
import java.util.Scanner;

public class Que_2 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double balence = sc.nextDouble();
		
		if(balence>=1000) {
			System.out.println("BALENCE OK");
		}else {
			System.out.println("LOW BALENCE");
		}
		sc.close();
		
	}

}