package repetitivos;

import java.util.Scanner;

public class def4_5 {
	 static int esvocal(String w) {
		    int k = 0;
		    if(w.compareTo("a") == 0||w.compareTo("e") == 0 || w.compareTo("i") == 0||w.compareTo("o") == 0||w.compareTo("u") == 0) {
		      k = 1;
		    }
		    return k;
		  }
		  static String eliminaSegVoc(String w) {
		    int i,lon,c = 0;
		    String y,z = "";
		    lon = w.length();
		    for(i = 1; i <= lon; i++) {
		      y = w.substring(i-1,i);
		      if(esvocal(y) == 1) {
		        c = c + 1;
		        if(c != 2) {
		          z = z + y;
		        }
		      }else {
		        z = z + y;
		      }
		    }
		    return z;
		  }
		  static String solucion(String cade, int k)
		  {  int i,lon,c=0;
		     String y,palabra="",nueFra=""; cade=cade+" ";
		     //sacamos la longitud de la cadena 
		     lon = cade.length();
		     for(i=1;i<=lon;i++)
		     {  y = cade.substring(i-1,i);
		        if(y.compareTo(" ")==0)
		        {  c=c+1;
		           if(c%2==0) { 
		             nueFra = nueFra + palabra + " ";
		           }
		           
		           palabra="";
		        }
		        else
		        { palabra = palabra + y;}
		     }
		     return nueFra;
		  }
		  public static void main(String [] args) {
		    Scanner sc = new Scanner(System.in);
		    int n;
		    String b,w;
		    b = sc.nextLine();
		    n = sc.nextInt();
		    w = solucion(b, n);
		    System.out.println(w);
		  }
		}

