package repetitivos;

import java.util.Scanner;
public class funcionfibo {
	static int fiboN(int n) {
		int a,b,d,i;
		a=-1;b=1;d=a+b;
        for(i=1;i<n;i++) {
        	a=b;
        	b=d;
        	d=a+b;
        }
        return fiboN(d);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n,fibN;
		n=sc.nextInt();
		fibN=fiboN(n);
        System.out.println("muestra el n termino: "+fibN); 
	}
	
}

