package matrices;

import java.util.Scanner;

public class matriz_uno{
    public static int v[][];
    public static int n,m;
    public static void llenar(){
    int i,j;
    Scanner sc=new Scanner(System.in);
    for(i=0;i<n;i++){
        for(j=0;j<m;j++){
            v[i][j]=sc.nextInt();
        }
    }
    }
    static public void mostrar(){
       int i,j;
       for(i=0;i<n;i++) {
    	   for(j=0;j<m;j++) {
    		   System.out.print(v[i][j]+"\t");
    	   }
    	   System.out.println();
       }
    }
    public static void mostrarMayorcol(){
        int i,j,may;
        for(i=0;i<m;i++){
            may=0;
            for(j=0;j<n;j++){
                if(v[j][i]>may){
                    may=v[j][i];
                }
                System.out.println(may);
            }
        }
    }
    public static void evatroele() {
    	int li=1,ls=n,c=1,k,i,j;
    	for(k=1;k<=n/2;k++) {
    		i=ls;
    	for(j=ls;j<=li;j--) {
    		v[i][j]=c;
    		c=c+1;
    	}
    	j=li;
    			for(i=ls-1;i>=li;i--) {
    				v[i][j]= c;
    				c=c+1;
    			}
    	j=ls;
    	for(i=ls-1;i<=li;i--) {
    		v[i][j]=c;
    		c=c+1;
    	}
    	i=li;
    	for(j=ls-1;j<=li+1;j--) {
    		v[i][j]=c;
    		c=c+1;
    	}
    	li=li+1;
    	ls=ls-1;
    	}
    	if(n/2==1) {
    		v[ls][li]=c;
    	}
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        m=sc.nextInt();
        v=new int[n][m];
        llenar();
        mostrar();
        mostrarMayorcol();
    }
}
