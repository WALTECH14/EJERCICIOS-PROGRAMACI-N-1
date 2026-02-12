package repetitivos;

import java.util.Scanner;

public class ejer2 {

	public static void main(String[] args) {
		Scanner lee=new Scanner(System.in);
		String cad=lee.nextLine();
		String vocal=lee.nextLine();
		int ele=cad.length();
		String w="";
		for (int i=1;i<=ele;i++) {
			String y=cad.substring(i-1,i);
			if(y.equals("a") || y.equals("e") || (y.equals("i") || y.equals("o") || y.equals("u")){
				y=vocal;
			}
			w=w+y;
		}
		System.out.print();
	}

}
