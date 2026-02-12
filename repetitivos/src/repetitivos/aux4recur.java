package repetitivos;

import java.util.Scanner;

public class aux4recur {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n,i,a,b,d;
		n=sc.nextInt();
		a=-1;b=1;d=a+b;
        for(i=1;i<n;i++) {
        	a=b;
        	b=d;
        	d=a+b;
        }
        System.out.println("muestra el n termino: "+d); 
	}
	
}
