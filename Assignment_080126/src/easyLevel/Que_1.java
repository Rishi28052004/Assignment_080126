package easyLevel;
import java.util.Scanner;

public class Que_1 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

        System.out.println("Enter the age: ");

        int age = input.nextInt();

        if(age>=18) {
            System.out.println("ELIGIBLE");
        }else {
            System.out.println("NOT ELIGIBLE");
            
     }

        input.close();
   }
}