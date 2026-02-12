package repetitivos;

import java.util.Scanner;

public class recursividad {
	static int sumatoria(int w) {
		if(w==1) {
			return 1;
		}else {
			return w + sumatoria(w-1);
		}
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
