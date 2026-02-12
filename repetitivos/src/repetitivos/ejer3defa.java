package repetitivos;

public class ejer3defa {
	public static int s1,s2,nuevo = 0;
	  static void mayMen(int w) {
	    int may,men,d;
	    may = 0; men = 9;
	    while(w!=0) {
	      d = w %10;
	      w = w / 10;
	      if(d % 2 == 0) {
	        if(d > may)
	          may = d;
	      }else {
	        if(d < men)
	          men = d;
	      }
	    }
	    s1 = may; s2 = men;
	  }
	  static void formar(int a, int b) {
	    nuevo = nuevo * 10 + a;
	    nuevo = nuevo * 10 + b;
	  }
	  public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    int n,i,x,ma,me;
	    System.out.println("intro n: ");
	    n = sc.nextInt();
	    for(i = 1; i <= n; i++) {
	      x = sc.nextInt();
	      mayMen(x);
	      ma = s1; me = s2;
	      formar(ma,me);
	    }
	    System.out.println(nuevo);
	  }

	}



