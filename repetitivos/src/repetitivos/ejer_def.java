package repetitivos;

import java.util.Scanner;

public class ejer_def {
		static int expo(int n){
		    int x=2;
		    int c=1;
		    for(int i=1;i<=n;i++){
		      int k1=x;
		      c=c+1;
		      if(c>x){
		         c=1;
		         x=x+1;
		      }
		    }
		    return k1;
		  }
		  static int exponen(int n){
		    int x=1;
		    int c=1;
		    for(int i=1;i<=n;i++){
		     int k2=x;
		      c=c+1;
		      if(c>x){
		        c=1;
		        x=x+1;
		      }
		    }
		    return k2;
		  }
		  static int den(int n){
		    int x=3;
		    int c=1;
		    for(int i=1;i<=n;i++){
		     int k3=x;
		      c=c+1;
		      if(c>x){
		        c=1;
		        x=x+1;
		      }
		    }
		    return k3;
		  } 
		  
		  public static void main(String[] args) {
		  Scanner arrow=new Scanner(System.in);
		  int n,x;
		  int s,sig,ps,ts;
		  System.out.println("intro n");
		  n=arrow.nextInt();
		  System.out.println("intro x");
		  x=arrow.nextInt();
		  sig=1;
		  ps=1;
		  ts=1;
		  
		  for(int i=1;i<=n;i++){
		      int d,g,q;
		      d=expo(n);
		      g=exponen(n);
		      q=den(n);
		    System.out.println(sig+"*"+(x+"^"d+"!"+"/"+q+"^"+g+"!");
		    ps=ps+1;
		    if(ps>ts){
		      sig=sig*-1;
		      ps=1;
		      ts=ts+1;
		    }
		  }
		 
		  }
