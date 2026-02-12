package repetitivos;

import java.util.Scanner;

public class aux1 {
    static int suma(int x, int y) {
    	int suma;
    	suma=x+y;
    	return suma;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc = new Scanner(System.in);
      int a,b,suma;
      System.out.println("Intro a y b");
      a=sc.nextInt();
      b=sc.nextInt();
      suma= suma(a,b);
      System.out.println("la suma es:"+suma);
	}

}
