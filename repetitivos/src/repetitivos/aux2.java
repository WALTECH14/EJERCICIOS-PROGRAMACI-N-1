package repetitivos;

import java.util.Scanner;

public class aux2 {
	static int sumatoria(int w) {
		int i,s;
		s=0;
		for(i=1;i<=w;i++) {
			s=s+i;
		}
		return s;
	}

	public static void main(String[] args) {
		//5 sum=1+2+3+4+5=15
		//5+(5-1)+((5-1)-1)+
		Scanner sc=new Scanner(System.in);
		int n,i,s;
		n=sc.nextInt();
		s=sumatoria(n); 
		System.out.println("la suma es: "+s);
	}

}
