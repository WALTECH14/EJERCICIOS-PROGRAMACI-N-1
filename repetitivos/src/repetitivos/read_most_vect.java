package repetitivos;

import java.util.Scanner;

public class read_most_vect {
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
	public static void main(String[] args) {
	int n;
	Scanner sc=new Scanner(System.in);
	System.out.print("n: ");
	n=sc.nextInt();
	while(n>20);
	llenarV(n);
	mostrarV(n);
	}

}