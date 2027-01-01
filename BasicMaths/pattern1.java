package patternproblemDSA;
import java.util.Scanner;

public class pattern1 {
	int n;
	void pattern(int a) {
		n = a;
		for(int i=1;i<=n;i++) {
			for(int j =1;j<=n;j++) {
				System.out.print("* ");			}
			System.out.println();
		}
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		pattern1 p = new pattern1();
		p.pattern(n);
	}
	

}
