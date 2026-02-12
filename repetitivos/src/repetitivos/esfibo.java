package repetitivos;

import java.util.Scanner;

public class esfibo {
	static int esfibo(int w) {
		int a,b,d,banderita;
		a=-1;b=1;d=a+b;banderita=0;
		while(d<w) {
			a=b;b=d;d=a+b;
		}
		if(d==w) {
			banderita=1;
		}
		return banderita;
	}

	public static void main(String[] args) {
		//13
		//0 1 1 2 3 5 8 13		
		Scanner sc=new Scanner(System.in);
		int n,i,x;
		n=sc.nextInt();
		for(i=1;i<=n;i++) {
		x=sc.nextInt();
		if(esfibo(x)==1) {
        	System.out.println("es fibo");
        }else {
        	System.out.println("no es fibo");
        }
        }
	}

}
