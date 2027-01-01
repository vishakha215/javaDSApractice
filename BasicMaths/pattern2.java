package patternproblemDSA;
import java.util.Scanner;


public class pattern2 {
	

	
		int n;
		int m;
		void pattern(int a,int b) {
			n = a;
			m = b;
			
			for(int i=1;i<=n;i++) {
				for(int j =1;j<=n;j++) {
					if(i==1 || i==n||j==1||j==m) {
						System.out.print("* ");	
					}
					else {
						System.out.print("  ");
					}
				
			}
			System.out.println();
		}
			
	}
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number");
			int n = sc.nextInt();
			System.out.println("ENter m");
			int m = sc.nextInt();
			pattern2 p = new pattern2();
			p.pattern(n,m);
		}
		

	}



