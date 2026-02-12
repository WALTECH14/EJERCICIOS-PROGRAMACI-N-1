package repetitivos;

import java.util.Scanner;

public class vect_rotar {
   static public int a[]=new int [20];
   static public void llenarV(int t) {
		int i;
		Scanner sc=new Scanner(System.in);
		for (i=1;i<=t;i++) {
			System.out.println("a["+i+"]=  ");
			a[i]=sc.nextInt();
		}
	}
	static public void mostrarV(int t) {
		int i;
		for (i=1;i<=t;i++) {
			System.out.println(""+a[i]);
		}
	}
	static public void rotarV(int t) {
		int k,i,y,pos,x;
		k=0;x=0;pos=0;
		for (i=1; i<=t;i++) {
			if(a[i]%2==0) {
				if(k==2) {
					x=a[i];
					pos=i;
					k=1;
				}else {
					y=a[i];
					a[i]=x;
					x=y;
				}
			}
			if(k!=0) {
				a[pos]=x;
			}
		}
	}
	public static void main(String[] args) {
	int n;
	Scanner sc=new Scanner(System.in);
	System.out.print("n: ");
	n=sc.nextInt();
	while (n>20);
	llenarV(n);
	rotarV(n);
	mostrarV(n);
	}
}
