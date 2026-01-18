package difficultLevel;
import java.util.Scanner;

public class Que_6 {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		int age = input.nextInt();
		double monthlySalary = input.nextDouble();
		int creditScore = input.nextInt();
		
		if(age >= 21 && monthlySalary >= 25000 && creditScore >=700 ) {
			System.out.println("LOAN APPROVED");
		}else {
			System.out.println("LOAN REJECTED");
		}
		
		input.close();
	}

}