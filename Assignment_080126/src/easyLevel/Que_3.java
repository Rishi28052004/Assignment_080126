package easyLevel;
import java.util.Scanner;

public class Que_3 {
	public static void main(String[] args) {
		
		Scanner rt = new Scanner(System.in);
		
		int num = rt.nextInt();
		
		if(num>0) {
			System.out.println("POSITIVE");
		}else if(num<0) {
			System.out.println("NEGETIVE");
		}else if(num == 0) {
			System.out.println("ZERO");
		}else {
			System.out.println("INVALID NUMBER");
		}
		rt.close();
		
	}

}