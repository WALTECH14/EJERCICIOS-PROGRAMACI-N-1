package repetitivos;

import java.util.Scanner;

public class Torres_de_hanoi_no_recursivo {
	static public int disco(int i) {
		int j,x=i+1;
		for (j=0;x%2==0;j++) {x=x/2;}
		return j;
	}
	static public int movimientos(int i, int d) {
		while(d--!=0) {
			i=i/2;
		}
		return (i+1)/2;
	}
	static public int direccion(int d, int n) {
		int x=2-(n+d)/2;
		return x;
	}
	
   public static void main(String[] args) {
	   try(Scanner sc=new Scanner(System.in)){
		   System.out.println("Introduce el numero de discos: ");
		   int n=sc.nextInt();
		   int limit=(int)Math.pow(2, n)-1;
		   for(int i=0;i<limit;i++) {
			   int disco=disco(i);
			   int origen = (movimientos(i,disco)*direccion(disco,n))%3;
			   int destino=(origen+direccion(disco,n))%3;
			   System.out.println("mover el disco |"+(disco+1)+"| de la torre |"+(origen+1)+"| la torre |"+(destino+1)+"|");
		   }
	   }
   }

   }

