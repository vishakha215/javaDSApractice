package patternproblemDSA;
import java.util.Scanner;

public class pattern6 {
	int n;
	void display(int a) {
		int n = a;
		for(int i = n;i>=1;i--) {
			for(int j = 1;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("ENter anumber");
		int n = sc.nextInt();
		pattern6 p = new pattern6();
		p.display(n);
		
	}


}
