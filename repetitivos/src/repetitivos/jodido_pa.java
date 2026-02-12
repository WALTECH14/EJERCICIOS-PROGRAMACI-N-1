package repetitivos;

public class jodido_pa {

	public static void main(String[] args) {
			    // TODO Auto-generated method stub
			    String frase = "caminante no hay camino se hace camino al andar ";
			    String palabra = "";
			    String vocales = "aeiou";
			    String nueva_frase = "";
			    int  cont = 0;
			    for(int i = 0 ; i < frase.length();i++) {
			      if(frase.charAt(i) != ' ') {
			        palabra = palabra + frase.charAt(i); 
			      }
			      else {
			        cont = cont + 1;
			        if(cont%2 != 0) {
			          String aux = "";
			          int cv = 0;
			          for(int j = 0; j < vocales.length();j++) {
			            cv = cant_vocales(palabra, vocales.charAt(j));
			            if(cv >= 2) {
			              aux = eliminar(palabra,vocales.charAt(j));
			              palabra =aux;
			            }
			            else {
			              aux = palabra;
			            }
			          }
			          nueva_frase = nueva_frase + aux + " ";
			        }
			        else {
			          nueva_frase = nueva_frase + palabra +" ";
			        }
			        palabra = "";
			      }
			    }
			    //int  cv = cant_vocales(palabra,'a');
			    //String nueva = eliminar(palabra,'a');
			    //System.out.println(nueva);
			    System.out.println(frase);
			    System.out.println(nueva_frase);
			  }

			  private static String eliminar(String palabra, char c) {
			    String aux = "";
			    for(int i = 0 ; i <palabra.length();i++) {
			      if(palabra.charAt(i) != c) {
			        aux = aux + palabra.charAt(i);
			      }
			    }
			    return aux;
			  }

			  private static int cant_vocales(String palabra, char c) {
			    int cont = 0;
			    for(int  i= 0 ; i < palabra.length();i++) {
			      if(palabra.charAt(i) == c) {
			        cont++;
			      }
			    }
			    return cont;
			  }
      }
	}
}
