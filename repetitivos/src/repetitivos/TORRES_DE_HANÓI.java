package repetitivos;

import java.util.Scanner;

public class TORRES_DE_HANÓI {
	static public void Hanoi(int n, int origen,int aux, int destino) {
		if(n==1) {
			System.out.println(" Disco"+n+"de la torre | "+origen+" | a la torre | "+destino+" |");
			}else{
				Hanoi(n-1,origen,destino,aux);
				System.out.println(" Disco"+n+"de la torre | "+origen+" | a la torre | "+destino+" |");
				Hanoi(n-1,aux,origen,destino);           }
		}
	 public static void main(String[]args) {
		 try(Scanner sc=new Scanner(System.in)){
			 int n;
			 System.out.println("Numero de discos: ");
			 n=sc.nextInt();
			 Hanoi(n,1,2,3);
		 }
	 }
	}     
		