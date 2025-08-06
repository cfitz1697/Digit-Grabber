import java.util.Scanner;
public class Q4 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Input a 4 digit #: ");
		int num = input.nextInt();
		
		int dig1 = num / 1000;
		int rem = num % 1000;
		int dig2 = rem / 100;
		rem = rem % 100;
		int dig3 = rem / 10;
		int dig4 = rem % 10;
		
		System.out.printf("%d\t%d\t%d\t%d", dig1, dig2, dig3, dig4);
	
		
	}
}
