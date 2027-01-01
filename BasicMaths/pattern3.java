package patternproblemDSA;
import java.util.Scanner;

public class pattern3 {
	int n;
	void p(int a) {
		n =a;
		for(int i=1;i<=n;i++) {
			for(int j =1;j<=i;j++) {
				System.out.print(i);
				//system.out.pritln(j)
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter n ");
		int n = sc.nextInt();
		pattern3 p1 = new pattern3();
		p1.p(n);
	}

}
