package repetitivos;

public class contar_pal {

	public static void main(String[] args) {
		int w; 
		{   int cp=0,lon,i;
			String y;
			w=w+"";
			lon=w.length();
			for(i=1;1<=lon;i++)
			{   y=w.substring(i-1,i);
				if(y.compareTo("")==0) {cp=cp+1;}
			}
			return cp
		}
	}

}
