package repetitivos;

import java.util.Scanner;

public class def4_1 {
    static int esimpar(int w) 
    {int i,y;
    for(i=1;i<=w;i++);
    if (w%2==1)y=w;
    return w;
    }
    static int descomp(int w) 
    {
    	int d;
    	while (w!=0) {
    		d=w%10;
    		w=w/10;
    	}
    	return w;
    }
    static int comp(int w) 
    {
    	int po=1,i;
    	for(i=1;i<=w;i++) {
    		w=w*po+w;
    		po=po*10;
    	}
    	return w;
    }
	public static void main(String[] args) {
     int n,i,x,d,k;
     Scanner sc=new Scanner(System.in);
     System.out.println("into n");
     n=sc.nextInt();
     for(i=1;i<=n;i++) 
     {
    	x=descomp(n);
    	if(n%2==1) {
    		d=comp(n);
    	}
    	else {
    		d=comp(n);
    	}
     k=d+d;
     }
  }
}